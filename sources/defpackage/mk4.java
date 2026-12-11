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
public final class mk4 extends vy0 implements nu7 {
    public static final int s1 = 0;
    public int h1;
    public final bv i1;
    public final t82 j1;
    public final TextView k1;
    public AnimatorSet l1;
    public final View m1;
    public int n1;
    public boolean o1;
    public lv2 p1;
    public final ArrayList q1;
    public final ArrayList r1;

    public mk4(am3 am3Var, ArrayList arrayList) {
        super(am3Var.getParentActivity(), false);
        F();
        this.r1 = arrayList;
        this.q1 = new ArrayList(am3Var.getMessagesController().I0);
        int i = 0;
        while (i < this.q1.size()) {
            if (((qh7) this.q1.get(i)).d()) {
                this.q1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = am3Var.getParentActivity();
        mc2 mc2Var = new mc2(this, parentActivity);
        this.b = mc2Var;
        mc2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, am.h1(), 51);
        layoutParams.topMargin = am.M(48.0f);
        View view = new View(parentActivity);
        this.m1 = view;
        hxb.h(jwb.V5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        bv bvVar = new bv((byte) 20, parentActivity, this);
        this.i1 = bvVar;
        bvVar.setTag(14);
        getContext();
        bvVar.setLayoutManager(new pa6(1, false));
        t82 t82Var = new t82(this, parentActivity, (byte) 4);
        this.j1 = t82Var;
        bvVar.setAdapter(t82Var);
        bvVar.setVerticalScrollBarEnabled(false);
        bvVar.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        bvVar.setClipToPadding(false);
        hxb.l(bvVar, 21, jwb.A5, null);
        bvVar.setOnScrollListener(new pq2(this, (byte) 13));
        bvVar.setOnItemClickListener(new lk4(this, (byte) 0));
        this.b.addView(bvVar, b1f.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.k1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        hxb.X(textView, jwb.j5, null);
        textView.setTextSize(1, 20.0f);
        hxb.G(textView, jwb.k5, null);
        hxb.C(textView, jwb.l5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(jh6.M0(2131750752, null));
        textView.setTypeface(am.o());
        this.b.addView(textView, b1f.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        ru7.e().b(this, ru7.n4);
    }

    public static ArrayList y0(e eVar, qh7 qh7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (fi3.B(longValue)) {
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
            if (qh7Var != null) {
                if (z) {
                    if (qh7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (qh7Var.i.contains(Long.valueOf(longValue))) {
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
        bv bvVar = this.i1;
        int childCount = bvVar.getChildCount();
        View view = this.m1;
        TextView textView = this.k1;
        if (childCount <= 0) {
            int paddingTop = bvVar.getPaddingTop();
            this.n1 = paddingTop;
            bvVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = bvVar.getChildAt(0);
        ie9 ie9Var = (ie9) bvVar.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && ie9Var != null && ie9Var.b() == 0) {
            z0(false);
            i = top;
        } else {
            z0(true);
        }
        if (this.n1 != i) {
            this.n1 = i;
            bvVar.setTopGlowOffset(i);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            am.e0(this.i1, new jn0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ru7.e().n(this, ru7.n4);
    }

    @Override
    public final void l0() {
        super.l0();
        bv bvVar = this.i1;
        if (bvVar != null) {
            try {
                int w0 = jwb.w0(jwb.Di, this.H0);
                if (w0 != this.h1) {
                    this.h1 = w0;
                    for (int i = 0; i < bvVar.getChildCount(); i++) {
                        View childAt = bvVar.getChildAt(i);
                        if ((childAt instanceof py0) && ((py0) childAt).getTextView() != null) {
                            ((py0) childAt).getTextView().setEmojiColor(w0);
                        }
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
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
        this.l1.addListener(new ri4((byte) 1, this, z));
        this.l1.start();
    }
}
