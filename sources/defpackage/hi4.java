package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class hi4 extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(ii4 ii4Var) {
        boolean z;
        char c;
        yrc M = yrc.M(hi4.class);
        M.H = ii4Var;
        StringBuilder sb = new StringBuilder(ii4Var.b);
        sb.append('|');
        sb.append(ii4Var.d);
        sb.append('|');
        sb.append((CharSequence) ii4Var.c);
        sb.append("|null|");
        sb.append(ii4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (ii4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = ii4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gi4 gi4Var = (gi4) obj;
            sb.append('|');
            sb.append(gi4Var.a);
            if (ii4Var.j.contains(gi4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = ii4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((ei4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (ii4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        ki4 ki4Var = (ki4) view;
        ii4 ii4Var = (ii4) yrcVar.H;
        View view2 = ki4.S;
        ii4 ii4Var2 = ki4Var.O;
        int i = 0;
        if (ii4Var2 != null && ii4Var2.a.equals(ii4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(ki4Var.P, ii4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (ii4Var.m == null && (ki4Var.J < 1.0f || ki4Var.M != null))) {
            ValueAnimator valueAnimator = ki4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ki4Var.M.cancel();
                ki4Var.M = null;
            }
            if (ki4Var.J < 1.0f) {
                ki4Var.J = 1.0f;
                for (int i2 = 0; i2 < ki4Var.getChildCount(); i2++) {
                    ki4Var.getChildAt(i2).setAlpha(1.0f);
                }
                ki4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = ki4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i3 = 0; i3 < ki4Var.getChildCount(); i3++) {
                ki4Var.getChildAt(i3).setAlpha(1.0f);
                ki4Var.getChildAt(i3).setTranslationY(0.0f);
            }
        }
        ki4Var.O = ii4Var;
        if (z3) {
            ki4Var.P = ii4Var.b;
            b24 b24Var = new b24(ki4Var, (byte) 20);
            if (ki4Var.isAttachedToWindow() && ki4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = ki4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    ki4Var.N.cancel();
                }
                int height = ki4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ki4Var.N = ofFloat;
                ofFloat.addUpdateListener(new lh4(ki4Var, (byte) 2));
                ofFloat.addListener(new di4(ki4Var, height, b24Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(k93.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = ki4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                b24Var.run();
            }
        } else if (z2 && ki4Var.P != null) {
            TextView textView = ki4Var.c;
            ArrayList arrayList = ki4Var.e;
            ArrayList arrayList2 = ii4Var.i;
            ArrayList arrayList3 = ii4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = ki4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i4 = 0;
            while (true) {
                if (z4) {
                    if (i4 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((fi4) arrayList4.get(i4)).getTag(), ((gi4) arrayList2.get(i4)).a) && TextUtils.equals(((fi4) arrayList4.get(i4)).getText().toString(), ((gi4) arrayList2.get(i4)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i4++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), ii4Var.c)) {
                            String str = ii4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new h34(ki4Var, str, (byte) 17)).start();
                        }
                        View view3 = ki4Var.h;
                        if ((view3 instanceof wh4) && (bool = ii4Var.f) != null) {
                            wh4 wh4Var = (wh4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != wh4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (wh4Var.isAttachedToWindow()) {
                                    wh4Var.b = wh4Var.a;
                                    wh4Var.c = wh4Var.s;
                                    wh4Var.d = uptimeMillis;
                                } else {
                                    wh4Var.d = -1L;
                                }
                                wh4Var.a = booleanValue;
                                wh4Var.s = uptimeMillis;
                                wh4Var.invalidate();
                            }
                        }
                        ki4Var.setSubtitle(null);
                        ki4Var.setClose(ii4Var.h);
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            ((fi4) arrayList4.get(i5)).a(ii4Var.j.contains(((gi4) arrayList2.get(i5)).a), true);
                        }
                        while (i < arrayList.size()) {
                            ji4 ji4Var = (ji4) arrayList.get(i);
                            ei4 ei4Var = (ei4) arrayList3.get(i);
                            if (!TextUtils.equals(ji4Var.getText(), ei4Var.a)) {
                                ji4Var.setText(ei4Var.a);
                            }
                            ji4Var.setEnabled(true);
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
                        fi4 fi4Var = (fi4) obj;
                        if (fi4Var.getTag() instanceof String) {
                            hashSet.add((String) fi4Var.getTag());
                        }
                    }
                    int height2 = ki4Var.getHeight();
                    ki4Var.a(ii4Var);
                    if (ki4Var.isAttachedToWindow() && height2 > 0 && ki4Var.M == null) {
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj2 = arrayList4.get(i);
                            i++;
                            fi4 fi4Var2 = (fi4) obj2;
                            if (!hashSet.contains(fi4Var2.getTag())) {
                                fi4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = ki4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ki4Var.K = height2;
                        ki4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ki4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new gm(ki4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new xi2(ki4Var, (byte) 28));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(k93.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            ki4Var.P = ii4Var.b;
            ki4Var.a(ii4Var);
        }
        Runnable runnable = ii4Var.m;
        if (runnable != null && ki4Var.M == null) {
            if (ki4Var.isAttachedToWindow() && ki4Var.getHeight() != 0) {
                h34 h34Var = new h34(new boolean[1], runnable, (byte) 18);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ki4Var.M = ofFloat3;
                ofFloat3.addUpdateListener(new gm(ki4Var, h34Var, (byte) 17));
                ki4Var.M.addListener(new xi2(h34Var, (byte) 26));
                ki4Var.M.setDuration(380L);
                ki4Var.M.setInterpolator(k93.h);
                ki4Var.M.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return TextUtils.equals((String) yrcVar.I, (String) yrcVar2.I);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ki4(i, z6cVar, context);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return ((ii4) yrcVar.H).a.equals(((ii4) yrcVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
