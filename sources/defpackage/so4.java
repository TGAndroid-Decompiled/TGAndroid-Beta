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
public final class so4 extends jz0 implements r18 {
    public static final int v1 = 0;
    public int k1;
    public final ev l1;
    public final w92 m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public lz2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public so4(bp3 bp3Var, ArrayList arrayList) {
        super(bp3Var.getParentActivity(), false);
        D();
        this.u1 = arrayList;
        this.t1 = new ArrayList(bp3Var.getMessagesController().L0);
        int i = 0;
        while (i < this.t1.size()) {
            if (((ko7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
        Activity parentActivity = bp3Var.getParentActivity();
        ud2 ud2Var = new ud2(this, parentActivity);
        this.b = ud2Var;
        ud2Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1(), 51);
        layoutParams.topMargin = cm.M(48.0f);
        View view = new View(parentActivity);
        this.p1 = view;
        m7c.h(j6c.P5, null, view);
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ev evVar = new ev((byte) 20, parentActivity, this);
        this.l1 = evVar;
        evVar.setTag(14);
        getContext();
        evVar.setLayoutManager(new ug6(1, false));
        w92 w92Var = new w92(this, parentActivity, (byte) 4);
        this.m1 = w92Var;
        evVar.setAdapter(w92Var);
        evVar.setVerticalScrollBarEnabled(false);
        evVar.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        evVar.setClipToPadding(false);
        m7c.l(evVar, 21, j6c.u5, null);
        evVar.setOnScrollListener(new gs2(this, (byte) 13));
        evVar.setOnItemClickListener(new qo4(this, (byte) 0));
        this.b.addView(evVar, zdf.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        m7c.X(textView, j6c.d5, null);
        textView.setTextSize(1, 20.0f);
        m7c.G(textView, j6c.e5, null);
        m7c.C(textView, j6c.f5, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
        textView.setGravity(16);
        textView.setText(on6.M0(2131750752, null));
        textView.setTypeface(cm.o());
        this.b.addView(textView, zdf.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        v18.e().b(this, v18.n4);
    }

    public static ArrayList x0(e eVar, ko7 ko7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (gl3.B(longValue)) {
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
            if (ko7Var != null) {
                if (z) {
                    if (ko7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (ko7Var.i.contains(Long.valueOf(longValue))) {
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
        ev evVar = this.l1;
        int childCount = evVar.getChildCount();
        View view = this.p1;
        TextView textView = this.n1;
        if (childCount <= 0) {
            int paddingTop = evVar.getPaddingTop();
            this.q1 = paddingTop;
            evVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = evVar.getChildAt(0);
        lm9 lm9Var = (lm9) evVar.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && lm9Var != null && lm9Var.b() == 0) {
            y0(false);
            i = top;
        } else {
            y0(true);
        }
        if (this.q1 != i) {
            this.q1 = i;
            evVar.setTopGlowOffset(i);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            cm.e0(this.l1, new ao0((byte) 11));
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v18.e().n(this, v18.n4);
    }

    @Override
    public final void k0() {
        super.k0();
        ev evVar = this.l1;
        if (evVar != null) {
            try {
                int u0 = j6c.u0(j6c.xi, this.K0);
                if (u0 != this.k1) {
                    this.k1 = u0;
                    for (int i = 0; i < evVar.getChildCount(); i++) {
                        View childAt = evVar.getChildAt(i);
                        if ((childAt instanceof dz0) && ((dz0) childAt).getTextView() != null) {
                            ((dz0) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void y0(boolean z) {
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
        this.o1.addListener(new ro4((byte) 0, this, z));
        this.o1.start();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
