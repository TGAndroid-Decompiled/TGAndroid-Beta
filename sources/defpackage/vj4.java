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
public final class vj4 extends ky0 implements zr7 {
    public static final int s1 = 0;
    public int h1;
    public final ru i1;
    public final p30 j1;
    public final TextView k1;
    public AnimatorSet l1;
    public final View m1;
    public int n1;
    public boolean o1;
    public dv2 p1;
    public final ArrayList q1;
    public final ArrayList r1;

    public vj4(rl3 rl3Var, ArrayList arrayList) {
        super(rl3Var.getParentActivity(), false);
        F();
        this.r1 = arrayList;
        this.q1 = new ArrayList(rl3Var.getMessagesController().G0);
        int i = 0;
        while (i < this.q1.size()) {
            if (((eg7) this.q1.get(i)).d()) {
                this.q1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = rl3Var.getParentActivity();
        ec2 ec2Var = new ec2(this, parentActivity);
        this.b = ec2Var;
        ec2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1(), 51);
        layoutParams.topMargin = ol.M(48.0f);
        View view = new View(parentActivity);
        this.m1 = view;
        uub.h(wtb.V5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ru ruVar = new ru((byte) 20, parentActivity, this);
        this.i1 = ruVar;
        ruVar.setTag(14);
        getContext();
        ruVar.setLayoutManager(new u86(1, false));
        p30 p30Var = new p30(this, parentActivity, (byte) 5);
        this.j1 = p30Var;
        ruVar.setAdapter(p30Var);
        ruVar.setVerticalScrollBarEnabled(false);
        ruVar.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        ruVar.setClipToPadding(false);
        uub.l(ruVar, 21, wtb.A5, null);
        ruVar.setOnScrollListener(new gq2(this, (byte) 13));
        ruVar.setOnItemClickListener(new uj4(this, (byte) 0));
        this.b.addView(ruVar, sye.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.k1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        uub.X(textView, wtb.j5, null);
        textView.setTextSize(1, 20.0f);
        uub.G(textView, wtb.k5, null);
        uub.C(textView, wtb.l5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(of6.M0(2131750750, null));
        textView.setTypeface(ol.o());
        this.b.addView(textView, sye.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        ds7.e().b(this, ds7.l4);
    }

    public static ArrayList y0(e eVar, eg7 eg7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (uh3.B(longValue)) {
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
            if (eg7Var != null) {
                if (z) {
                    if (eg7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (eg7Var.i.contains(Long.valueOf(longValue))) {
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

    public final void A0() {
        ru ruVar = this.i1;
        int childCount = ruVar.getChildCount();
        View view = this.m1;
        TextView textView = this.k1;
        if (childCount <= 0) {
            int paddingTop = ruVar.getPaddingTop();
            this.n1 = paddingTop;
            ruVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ruVar.getChildAt(0);
        vb9 vb9Var = (vb9) ruVar.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && vb9Var != null && vb9Var.b() == 0) {
            z0(false);
            i = top;
        } else {
            z0(true);
        }
        if (this.n1 != i) {
            this.n1 = i;
            ruVar.setTopGlowOffset(i);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            ol.e0(this.i1, new ym0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ds7.e().n(this, ds7.l4);
    }

    @Override
    public final void l0() {
        super.l0();
        ru ruVar = this.i1;
        if (ruVar != null) {
            try {
                int v0 = wtb.v0(wtb.Fi, this.H0);
                if (v0 != this.h1) {
                    this.h1 = v0;
                    for (int i = 0; i < ruVar.getChildCount(); i++) {
                        View childAt = ruVar.getChildAt(i);
                        if ((childAt instanceof ey0) && ((ey0) childAt).getTextView() != null) {
                            ((ey0) childAt).getTextView().setEmojiColor(v0);
                        }
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final boolean z() {
        return false;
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
        this.l1.addListener(new zh4((byte) 1, this, z));
        this.l1.start();
    }
}
