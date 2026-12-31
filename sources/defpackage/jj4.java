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
public final class jj4 extends sy0 implements ss7 {
    public static final int v1 = 0;
    public int k1;
    public final pv l1;
    public final st m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public mm2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public jj4(jl3 jl3Var, ArrayList arrayList) {
        super(jl3Var.getParentActivity(), false);
        D();
        this.u1 = arrayList;
        this.t1 = new ArrayList(jl3Var.getMessagesController().L0);
        int i = 0;
        while (i < this.t1.size()) {
            if (((mf7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = jl3Var.getParentActivity();
        ya2 ya2Var = new ya2(this, parentActivity);
        this.b = ya2Var;
        ya2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(48.0f);
        View view = new View(parentActivity);
        this.p1 = view;
        bwe.h(ave.P5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        pv pvVar = new pv((byte) 20, parentActivity, this);
        this.l1 = pvVar;
        pvVar.setTag(14);
        getContext();
        pvVar.setLayoutManager(new l86(1, false));
        st stVar = new st((byte) 8, parentActivity, this);
        this.m1 = stVar;
        pvVar.setAdapter(stVar);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        pvVar.setClipToPadding(false);
        bwe.l(pvVar, 21, ave.u5, null);
        pvVar.setOnScrollListener(new qo2(this, (byte) 15));
        pvVar.setOnItemClickListener(new si4(this, (byte) 1));
        this.b.addView(pvVar, g2i.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        bwe.X(textView, ave.d5, null);
        textView.setTextSize(1, 20.0f);
        bwe.G(textView, ave.e5, null);
        bwe.C(textView, ave.f5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(rf6.M0(2131750716, null));
        textView.setTypeface(pm.o());
        this.b.addView(textView, g2i.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        ws7.e().b(this, ws7.r4);
    }

    public static ArrayList y0(e eVar, mf7 mf7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (nth.B(longValue)) {
                TLRPC.EncryptedChat c1 = eVar.getMessagesController().c1(Integer.valueOf((int) (longValue & 4294967295L)));
                if (c1 != null) {
                    longValue = c1.user_id;
                    if (arrayList2.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (mf7Var != null) {
                if (z) {
                    if (mf7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (mf7Var.i.contains(Long.valueOf(longValue))) {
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
        pv pvVar = this.l1;
        int childCount = pvVar.getChildCount();
        View view = this.p1;
        TextView textView = this.n1;
        if (childCount <= 0) {
            int paddingTop = pvVar.getPaddingTop();
            this.q1 = paddingTop;
            pvVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = pvVar.getChildAt(0);
        bb9 bb9Var = (bb9) pvVar.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && bb9Var != null && bb9Var.b() == 0) {
            z0(false);
            i = top;
        } else {
            z0(true);
        }
        if (this.q1 != i) {
            this.q1 = i;
            pvVar.setTopGlowOffset(i);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            pm.e0(this.l1, new un0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ws7.e().n(this, ws7.r4);
    }

    @Override
    public final void l0() {
        super.l0();
        pv pvVar = this.l1;
        if (pvVar != null) {
            try {
                int u0 = ave.u0(ave.xi, this.K0);
                if (u0 != this.k1) {
                    this.k1 = u0;
                    for (int i = 0; i < pvVar.getChildCount(); i++) {
                        View childAt = pvVar.getChildAt(i);
                        if ((childAt instanceof my0) && ((my0) childAt).getTextView() != null) {
                            ((my0) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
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
        View view = this.p1;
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
        AnimatorSet animatorSet = this.o1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.o1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.o1.setDuration(150L);
        this.o1.addListener(new ij4(this, z, (byte) 0));
        this.o1.start();
    }
}
