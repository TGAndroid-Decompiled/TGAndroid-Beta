package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class je4 extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(ke4 ke4Var) {
        boolean z;
        char c;
        d3f M = d3f.M(je4.class);
        M.H = ke4Var;
        StringBuilder sb = new StringBuilder(ke4Var.b);
        sb.append('|');
        sb.append(ke4Var.d);
        sb.append('|');
        sb.append((CharSequence) ke4Var.c);
        sb.append("|null|");
        sb.append(ke4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (ke4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = ke4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ie4 ie4Var = (ie4) obj;
            sb.append('|');
            sb.append(ie4Var.a);
            if (ke4Var.j.contains(ie4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = ke4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((ge4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (ke4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        me4 me4Var = (me4) view;
        ke4 ke4Var = (ke4) d3fVar.H;
        View view2 = me4.S;
        ke4 ke4Var2 = me4Var.O;
        int i = 0;
        if (ke4Var2 != null && ke4Var2.a.equals(ke4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(me4Var.P, ke4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (ke4Var.m == null && (me4Var.J < 1.0f || me4Var.M != null))) {
            ValueAnimator valueAnimator = me4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                me4Var.M.cancel();
                me4Var.M = null;
            }
            if (me4Var.J < 1.0f) {
                me4Var.J = 1.0f;
                for (int i2 = 0; i2 < me4Var.getChildCount(); i2++) {
                    me4Var.getChildAt(i2).setAlpha(1.0f);
                }
                me4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = me4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i3 = 0; i3 < me4Var.getChildCount(); i3++) {
                me4Var.getChildAt(i3).setAlpha(1.0f);
                me4Var.getChildAt(i3).setTranslationY(0.0f);
            }
        }
        me4Var.O = ke4Var;
        if (z3) {
            me4Var.P = ke4Var.b;
            wy3 wy3Var = new wy3(me4Var, (byte) 20);
            if (me4Var.isAttachedToWindow() && me4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = me4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    me4Var.N.cancel();
                }
                int height = me4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                me4Var.N = ofFloat;
                ofFloat.addUpdateListener(new nd4(me4Var, (byte) 2));
                ofFloat.addListener(new fe4(me4Var, height, wy3Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(h63.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = me4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                wy3Var.run();
            }
        } else if (z2 && me4Var.P != null) {
            TextView textView = me4Var.c;
            ArrayList arrayList = me4Var.e;
            ArrayList arrayList2 = ke4Var.i;
            ArrayList arrayList3 = ke4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = me4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i4 = 0;
            while (true) {
                if (z4) {
                    if (i4 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((he4) arrayList4.get(i4)).getTag(), ((ie4) arrayList2.get(i4)).a) && TextUtils.equals(((he4) arrayList4.get(i4)).getText().toString(), ((ie4) arrayList2.get(i4)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i4++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), ke4Var.c)) {
                            String str = ke4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new b04(me4Var, str, (byte) 17)).start();
                        }
                        View view3 = me4Var.h;
                        if ((view3 instanceof yd4) && (bool = ke4Var.f) != null) {
                            yd4 yd4Var = (yd4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != yd4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (yd4Var.isAttachedToWindow()) {
                                    yd4Var.b = yd4Var.a;
                                    yd4Var.c = yd4Var.s;
                                    yd4Var.d = uptimeMillis;
                                } else {
                                    yd4Var.d = -1L;
                                }
                                yd4Var.a = booleanValue;
                                yd4Var.s = uptimeMillis;
                                yd4Var.invalidate();
                            }
                        }
                        me4Var.setSubtitle(null);
                        me4Var.setClose(ke4Var.h);
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            ((he4) arrayList4.get(i5)).a(ke4Var.j.contains(((ie4) arrayList2.get(i5)).a), true);
                        }
                        while (i < arrayList.size()) {
                            le4 le4Var = (le4) arrayList.get(i);
                            ge4 ge4Var = (ge4) arrayList3.get(i);
                            if (!TextUtils.equals(le4Var.getText(), ge4Var.a)) {
                                le4Var.setText(ge4Var.a);
                            }
                            le4Var.setEnabled(true);
                            i++;
                        }
                    }
                } else {
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList4.get(i6);
                        i6++;
                        he4 he4Var = (he4) obj;
                        if (he4Var.getTag() instanceof String) {
                            hashSet.add((String) he4Var.getTag());
                        }
                    }
                    int height2 = me4Var.getHeight();
                    me4Var.a(ke4Var);
                    if (me4Var.isAttachedToWindow() && height2 > 0 && me4Var.M == null) {
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj2 = arrayList4.get(i);
                            i++;
                            he4 he4Var2 = (he4) obj2;
                            if (!hashSet.contains(he4Var2.getTag())) {
                                he4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = me4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        me4Var.K = height2;
                        me4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        me4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new rl(me4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new ch2(me4Var, (byte) 29));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(h63.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            me4Var.P = ke4Var.b;
            me4Var.a(ke4Var);
        }
        Runnable runnable = ke4Var.m;
        if (runnable != null && me4Var.M == null) {
            if (me4Var.isAttachedToWindow() && me4Var.getHeight() != 0) {
                b04 b04Var = new b04(new boolean[1], runnable, (byte) 18);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                me4Var.M = ofFloat3;
                ofFloat3.addUpdateListener(new rl(me4Var, b04Var, (byte) 17));
                me4Var.M.addListener(new ch2(b04Var, (byte) 27));
                me4Var.M.setDuration(380L);
                me4Var.M.setInterpolator(h63.h);
                me4Var.M.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return TextUtils.equals((String) d3fVar.I, (String) d3fVar2.I);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new me4(i, wieVar, context);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return ((ke4) d3fVar.H).a.equals(((ke4) d3fVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
