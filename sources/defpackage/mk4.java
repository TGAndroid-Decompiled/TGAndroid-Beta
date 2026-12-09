package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mk4 extends vy0 implements zu7 {
    public static final int s1 = 0;
    public int h1;
    public final cv i1;
    public final a40 j1;
    public final TextView k1;
    public AnimatorSet l1;
    public final View m1;
    public int n1;
    public boolean o1;
    public nv2 p1;
    public final ArrayList q1;
    public final ArrayList r1;

    public mk4(bm3 bm3Var, ArrayList arrayList) {
        super(bm3Var.getParentActivity(), false);
        G();
        this.r1 = arrayList;
        this.q1 = new ArrayList(bm3Var.getMessagesController().I0);
        int i = 0;
        while (i < this.q1.size()) {
            if (((di7) this.q1.get(i)).d()) {
                this.q1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = bm3Var.getParentActivity();
        oc2 oc2Var = new oc2(this, parentActivity);
        this.b = oc2Var;
        oc2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M(48.0f);
        View view = new View(parentActivity);
        this.m1 = view;
        lxb.h(nwb.V5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        cv cvVar = new cv((byte) 20, parentActivity, this);
        this.i1 = cvVar;
        cvVar.setTag(14);
        getContext();
        cvVar.setLayoutManager(new ra6(1, false));
        a40 a40Var = new a40(this, parentActivity, (byte) 5);
        this.j1 = a40Var;
        cvVar.setAdapter(a40Var);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        cvVar.setClipToPadding(false);
        lxb.l(cvVar, 21, nwb.A5, null);
        cvVar.setOnScrollListener(new qq2(this, (byte) 13));
        cvVar.setOnItemClickListener(new lk4(this, (byte) 0));
        this.b.addView(cvVar, k1f.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.k1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        lxb.X(textView, nwb.j5, null);
        textView.setTextSize(1, 20.0f);
        lxb.G(textView, nwb.k5, null);
        lxb.C(textView, nwb.l5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(kh6.M0(2131750751, null));
        textView.setTypeface(bm.o());
        this.b.addView(textView, k1f.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        dv7.e().b(this, dv7.n4);
    }

    public static ArrayList y0(e eVar, di7 di7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (gi3.B(longValue)) {
                TLRPC.EncryptedChat a1 = eVar.getMessagesController().a1(Integer.valueOf((int) (longValue & 4294967295L)));
                if (a1 != null) {
                    longValue = a1.user_id;
                    if (arrayList2.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (di7Var != null) {
                if (z) {
                    if (di7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (di7Var.i.contains(Long.valueOf(longValue))) {
                    continue;
                }
            }
            arrayList2.add(Long.valueOf(longValue));
            if (z2) {
                break;
            }
        }
        return arrayList2;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        cv cvVar = this.i1;
        int childCount = cvVar.getChildCount();
        View view = this.m1;
        TextView textView = this.k1;
        if (childCount <= 0) {
            int paddingTop = cvVar.getPaddingTop();
            this.n1 = paddingTop;
            cvVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = cvVar.getChildAt(0);
        re9 re9Var = (re9) cvVar.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && re9Var != null && re9Var.b() == 0) {
            z0(false);
            i = top;
        } else {
            z0(true);
        }
        if (this.n1 != i) {
            this.n1 = i;
            cvVar.setTopGlowOffset(i);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.n4) {
            bm.e0(this.i1, new jn0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        dv7.e().n(this, dv7.n4);
    }

    @Override
    public final void l0() {
        super.l0();
        cv cvVar = this.i1;
        if (cvVar != null) {
            try {
                int w0 = nwb.w0(nwb.Di, this.H0);
                if (w0 != this.h1) {
                    this.h1 = w0;
                    for (int i = 0; i < cvVar.getChildCount(); i++) {
                        View childAt = cvVar.getChildAt(i);
                        if ((childAt instanceof py0) && ((py0) childAt).getTextView() != null) {
                            ((py0) childAt).getTextView().setEmojiColor(w0);
                        }
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final void z0(boolean z) {
        Integer num;
        float f;
        View view = this.m1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.l1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.l1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.l1.setDuration(150L);
        this.l1.addListener(new si4((byte) 1, this, z));
        this.l1.start();
    }
}
