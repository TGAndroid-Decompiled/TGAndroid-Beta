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
public final class ik4 extends qy0 implements ut7 {
    public static final int s1 = 0;
    public int h1;
    public final xu i1;
    public final v30 j1;
    public final TextView k1;
    public AnimatorSet l1;
    public final View m1;
    public int n1;
    public boolean o1;
    public yv2 p1;
    public final ArrayList q1;
    public final ArrayList r1;

    public ik4(xl3 xl3Var, ArrayList arrayList) {
        super(xl3Var.getParentActivity(), false);
        F();
        this.r1 = arrayList;
        this.q1 = new ArrayList(xl3Var.getMessagesController().I0);
        int i = 0;
        while (i < this.q1.size()) {
            if (((wg7) this.q1.get(i)).d()) {
                this.q1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = xl3Var.getParentActivity();
        jc2 jc2Var = new jc2(this, parentActivity);
        this.b = jc2Var;
        jc2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ul.g1(), 51);
        layoutParams.topMargin = ul.M(48.0f);
        View view = new View(parentActivity);
        this.m1 = view;
        qwb.h(svb.V5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        xu xuVar = new xu((byte) 20, parentActivity, this);
        this.i1 = xuVar;
        xuVar.setTag(14);
        getContext();
        xuVar.setLayoutManager(new l96(1, false));
        v30 v30Var = new v30(this, parentActivity, (byte) 5);
        this.j1 = v30Var;
        xuVar.setAdapter(v30Var);
        xuVar.setVerticalScrollBarEnabled(false);
        xuVar.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        xuVar.setClipToPadding(false);
        qwb.l(xuVar, 21, svb.A5, null);
        xuVar.setOnScrollListener(new lq2(this, (byte) 13));
        xuVar.setOnItemClickListener(new hk4(this, (byte) 0));
        this.b.addView(xuVar, n0f.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.k1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        qwb.X(textView, svb.j5, null);
        textView.setTextSize(1, 20.0f);
        qwb.G(textView, svb.k5, null);
        qwb.C(textView, svb.l5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(fg6.M0(2131750751, null));
        textView.setTypeface(ul.o());
        this.b.addView(textView, n0f.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        yt7.e().b(this, yt7.n4);
    }

    public static ArrayList y0(e eVar, wg7 wg7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (ai3.B(longValue)) {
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
            if (wg7Var != null) {
                if (z) {
                    if (wg7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (wg7Var.i.contains(Long.valueOf(longValue))) {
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
        xu xuVar = this.i1;
        int childCount = xuVar.getChildCount();
        View view = this.m1;
        TextView textView = this.k1;
        if (childCount <= 0) {
            int paddingTop = xuVar.getPaddingTop();
            this.n1 = paddingTop;
            xuVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = xuVar.getChildAt(0);
        md9 md9Var = (md9) xuVar.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && md9Var != null && md9Var.b() == 0) {
            z0(false);
            i = top;
        } else {
            z0(true);
        }
        if (this.n1 != i) {
            this.n1 = i;
            xuVar.setTopGlowOffset(i);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            ul.e0(this.i1, new en0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yt7.e().n(this, yt7.n4);
    }

    @Override
    public final void l0() {
        super.l0();
        xu xuVar = this.i1;
        if (xuVar != null) {
            try {
                int w0 = svb.w0(svb.Di, this.H0);
                if (w0 != this.h1) {
                    this.h1 = w0;
                    for (int i = 0; i < xuVar.getChildCount(); i++) {
                        View childAt = xuVar.getChildAt(i);
                        if ((childAt instanceof ky0) && ((ky0) childAt).getTextView() != null) {
                            ((ky0) childAt).getTextView().setEmojiColor(w0);
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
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
        this.l1.addListener(new oi4((byte) 1, this, z));
        this.l1.start();
    }
}
