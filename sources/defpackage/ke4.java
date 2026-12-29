package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class ke4 extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(le4 le4Var) {
        boolean z;
        char c;
        v6f M = v6f.M(ke4.class);
        M.H = le4Var;
        StringBuilder sb = new StringBuilder(le4Var.b);
        sb.append('|');
        sb.append(le4Var.d);
        sb.append('|');
        sb.append((CharSequence) le4Var.c);
        sb.append("|null|");
        sb.append(le4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (le4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = le4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            je4 je4Var = (je4) obj;
            sb.append('|');
            sb.append(je4Var.a);
            if (le4Var.j.contains(je4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = le4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((he4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (le4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        ne4 ne4Var = (ne4) view;
        le4 le4Var = (le4) v6fVar.H;
        View view2 = ne4.S;
        le4 le4Var2 = ne4Var.O;
        int i = 0;
        if (le4Var2 != null && le4Var2.a.equals(le4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(ne4Var.P, le4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (le4Var.m == null && (ne4Var.J < 1.0f || ne4Var.M != null))) {
            ValueAnimator valueAnimator = ne4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ne4Var.M.cancel();
                ne4Var.M = null;
            }
            if (ne4Var.J < 1.0f) {
                ne4Var.J = 1.0f;
                for (int i2 = 0; i2 < ne4Var.getChildCount(); i2++) {
                    ne4Var.getChildAt(i2).setAlpha(1.0f);
                }
                ne4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = ne4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i3 = 0; i3 < ne4Var.getChildCount(); i3++) {
                ne4Var.getChildAt(i3).setAlpha(1.0f);
                ne4Var.getChildAt(i3).setTranslationY(0.0f);
            }
        }
        ne4Var.O = le4Var;
        if (z3) {
            ne4Var.P = le4Var.b;
            xy3 xy3Var = new xy3(ne4Var, (byte) 20);
            if (ne4Var.isAttachedToWindow() && ne4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = ne4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    ne4Var.N.cancel();
                }
                int height = ne4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ne4Var.N = ofFloat;
                ofFloat.addUpdateListener(new od4(ne4Var, (byte) 2));
                ofFloat.addListener(new ge4(ne4Var, height, xy3Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(i63.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = ne4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                xy3Var.run();
            }
        } else if (z2 && ne4Var.P != null) {
            TextView textView = ne4Var.c;
            ArrayList arrayList = ne4Var.e;
            ArrayList arrayList2 = le4Var.i;
            ArrayList arrayList3 = le4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = ne4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i4 = 0;
            while (true) {
                if (z4) {
                    if (i4 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((ie4) arrayList4.get(i4)).getTag(), ((je4) arrayList2.get(i4)).a) && TextUtils.equals(((ie4) arrayList4.get(i4)).getText().toString(), ((je4) arrayList2.get(i4)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i4++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), le4Var.c)) {
                            String str = le4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new c04(ne4Var, str, (byte) 17)).start();
                        }
                        View view3 = ne4Var.h;
                        if ((view3 instanceof zd4) && (bool = le4Var.f) != null) {
                            zd4 zd4Var = (zd4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != zd4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (zd4Var.isAttachedToWindow()) {
                                    zd4Var.b = zd4Var.a;
                                    zd4Var.c = zd4Var.s;
                                    zd4Var.d = uptimeMillis;
                                } else {
                                    zd4Var.d = -1L;
                                }
                                zd4Var.a = booleanValue;
                                zd4Var.s = uptimeMillis;
                                zd4Var.invalidate();
                            }
                        }
                        ne4Var.setSubtitle(null);
                        ne4Var.setClose(le4Var.h);
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            ((ie4) arrayList4.get(i5)).a(le4Var.j.contains(((je4) arrayList2.get(i5)).a), true);
                        }
                        while (i < arrayList.size()) {
                            me4 me4Var = (me4) arrayList.get(i);
                            he4 he4Var = (he4) arrayList3.get(i);
                            if (!TextUtils.equals(me4Var.getText(), he4Var.a)) {
                                me4Var.setText(he4Var.a);
                            }
                            me4Var.setEnabled(true);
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
                        ie4 ie4Var = (ie4) obj;
                        if (ie4Var.getTag() instanceof String) {
                            hashSet.add((String) ie4Var.getTag());
                        }
                    }
                    int height2 = ne4Var.getHeight();
                    ne4Var.a(le4Var);
                    if (ne4Var.isAttachedToWindow() && height2 > 0 && ne4Var.M == null) {
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj2 = arrayList4.get(i);
                            i++;
                            ie4 ie4Var2 = (ie4) obj2;
                            if (!hashSet.contains(ie4Var2.getTag())) {
                                ie4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = ne4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ne4Var.K = height2;
                        ne4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ne4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new rl(ne4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new dh2(ne4Var, (byte) 29));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(i63.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            ne4Var.P = le4Var.b;
            ne4Var.a(le4Var);
        }
        Runnable runnable = le4Var.m;
        if (runnable != null && ne4Var.M == null) {
            if (ne4Var.isAttachedToWindow() && ne4Var.getHeight() != 0) {
                c04 c04Var = new c04(new boolean[1], runnable, (byte) 18);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ne4Var.M = ofFloat3;
                ofFloat3.addUpdateListener(new rl(ne4Var, c04Var, (byte) 17));
                ne4Var.M.addListener(new dh2(c04Var, (byte) 27));
                ne4Var.M.setDuration(380L);
                ne4Var.M.setInterpolator(i63.h);
                ne4Var.M.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return TextUtils.equals((String) v6fVar.I, (String) v6fVar2.I);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ne4(i, uleVar, context);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return ((le4) v6fVar.H).a.equals(((le4) v6fVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
