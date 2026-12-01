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
public final class bj4 extends yx0 implements gr7 {
    public static final int s1 = 0;
    public int h1;
    public final eu i1;
    public final c30 j1;
    public final TextView k1;
    public AnimatorSet l1;
    public final View m1;
    public int n1;
    public boolean o1;
    public ku2 p1;
    public final ArrayList q1;
    public final ArrayList r1;

    public bj4(yk3 yk3Var, ArrayList arrayList) {
        super(yk3Var.getParentActivity(), false);
        G();
        this.r1 = arrayList;
        this.q1 = new ArrayList(yk3Var.getMessagesController().G0);
        int i = 0;
        while (i < this.q1.size()) {
            if (((lf7) this.q1.get(i)).d()) {
                this.q1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = yk3Var.getParentActivity();
        rb2 rb2Var = new rb2(this, parentActivity);
        this.b = rb2Var;
        rb2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M(48.0f);
        View view = new View(parentActivity);
        this.m1 = view;
        xtb.h(zsb.V5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        eu euVar = new eu((byte) 20, parentActivity, this);
        this.i1 = euVar;
        euVar.setTag(14);
        getContext();
        euVar.setLayoutManager(new a86(1, false));
        c30 c30Var = new c30(this, parentActivity, (byte) 5);
        this.j1 = c30Var;
        euVar.setAdapter(c30Var);
        euVar.setVerticalScrollBarEnabled(false);
        euVar.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        euVar.setClipToPadding(false);
        xtb.l(euVar, 21, zsb.A5, null);
        euVar.setOnScrollListener(new tp2(this, (byte) 13));
        euVar.setOnItemClickListener(new aj4(this, (byte) 0));
        this.b.addView(euVar, rxe.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.k1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        xtb.X(textView, zsb.j5, null);
        textView.setTextSize(1, 20.0f);
        xtb.G(textView, zsb.k5, null);
        xtb.C(textView, zsb.l5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(ue6.M0(2131750750, null));
        textView.setTypeface(gl.o());
        this.b.addView(textView, rxe.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        kr7.e().b(this, kr7.l4);
    }

    public static ArrayList y0(e eVar, lf7 lf7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (bh3.B(longValue)) {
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
            if (lf7Var != null) {
                if (z) {
                    if (lf7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (lf7Var.i.contains(Long.valueOf(longValue))) {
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
        eu euVar = this.i1;
        int childCount = euVar.getChildCount();
        View view = this.m1;
        TextView textView = this.k1;
        if (childCount <= 0) {
            int paddingTop = euVar.getPaddingTop();
            this.n1 = paddingTop;
            euVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = euVar.getChildAt(0);
        ab9 ab9Var = (ab9) euVar.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && ab9Var != null && ab9Var.b() == 0) {
            z0(false);
            i = top;
        } else {
            z0(true);
        }
        if (this.n1 != i) {
            this.n1 = i;
            euVar.setTopGlowOffset(i);
            textView.setTranslationY(this.n1);
            view.setTranslationY(this.n1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.l4) {
            gl.e0(this.i1, new mm0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        kr7.e().n(this, kr7.l4);
    }

    @Override
    public final void l0() {
        super.l0();
        eu euVar = this.i1;
        if (euVar != null) {
            try {
                int v0 = zsb.v0(zsb.Fi, this.H0);
                if (v0 != this.h1) {
                    this.h1 = v0;
                    for (int i = 0; i < euVar.getChildCount(); i++) {
                        View childAt = euVar.getChildAt(i);
                        if ((childAt instanceof sx0) && ((sx0) childAt).getTextView() != null) {
                            ((sx0) childAt).getTextView().setEmojiColor(v0);
                        }
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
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
        this.l1.addListener(new eh4((byte) 1, this, z));
        this.l1.start();
    }
}
