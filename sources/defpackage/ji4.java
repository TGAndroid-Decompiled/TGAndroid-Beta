package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class ji4 extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(ki4 ki4Var) {
        boolean z;
        char c;
        htc M = htc.M(ji4.class);
        M.H = ki4Var;
        StringBuilder sb = new StringBuilder(ki4Var.b);
        sb.append('|');
        sb.append(ki4Var.d);
        sb.append('|');
        sb.append((CharSequence) ki4Var.c);
        sb.append("|null|");
        sb.append(ki4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (ki4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = ki4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ii4 ii4Var = (ii4) obj;
            sb.append('|');
            sb.append(ii4Var.a);
            if (ki4Var.j.contains(ii4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = ki4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((gi4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (ki4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        mi4 mi4Var = (mi4) view;
        ki4 ki4Var = (ki4) htcVar.H;
        View view2 = mi4.S;
        ki4 ki4Var2 = mi4Var.O;
        int i = 0;
        if (ki4Var2 != null && ki4Var2.a.equals(ki4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(mi4Var.P, ki4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (ki4Var.m == null && (mi4Var.J < 1.0f || mi4Var.M != null))) {
            ValueAnimator valueAnimator = mi4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                mi4Var.M.cancel();
                mi4Var.M = null;
            }
            if (mi4Var.J < 1.0f) {
                mi4Var.J = 1.0f;
                for (int i2 = 0; i2 < mi4Var.getChildCount(); i2++) {
                    mi4Var.getChildAt(i2).setAlpha(1.0f);
                }
                mi4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = mi4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i3 = 0; i3 < mi4Var.getChildCount(); i3++) {
                mi4Var.getChildAt(i3).setAlpha(1.0f);
                mi4Var.getChildAt(i3).setTranslationY(0.0f);
            }
        }
        mi4Var.O = ki4Var;
        if (z3) {
            mi4Var.P = ki4Var.b;
            j24 j24Var = new j24(mi4Var, (byte) 19);
            if (mi4Var.isAttachedToWindow() && mi4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = mi4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    mi4Var.N.cancel();
                }
                int height = mi4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                mi4Var.N = ofFloat;
                ofFloat.addUpdateListener(new nh4(mi4Var, (byte) 2));
                ofFloat.addListener(new fi4(mi4Var, height, j24Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(m93.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = mi4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                j24Var.run();
            }
        } else if (z2 && mi4Var.P != null) {
            TextView textView = mi4Var.c;
            ArrayList arrayList = mi4Var.e;
            ArrayList arrayList2 = ki4Var.i;
            ArrayList arrayList3 = ki4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = mi4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i4 = 0;
            while (true) {
                if (z4) {
                    if (i4 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((hi4) arrayList4.get(i4)).getTag(), ((ii4) arrayList2.get(i4)).a) && TextUtils.equals(((hi4) arrayList4.get(i4)).getText().toString(), ((ii4) arrayList2.get(i4)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i4++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), ki4Var.c)) {
                            String str = ki4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new j34(mi4Var, str, (byte) 17)).start();
                        }
                        View view3 = mi4Var.h;
                        if ((view3 instanceof yh4) && (bool = ki4Var.f) != null) {
                            yh4 yh4Var = (yh4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != yh4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (yh4Var.isAttachedToWindow()) {
                                    yh4Var.b = yh4Var.a;
                                    yh4Var.c = yh4Var.s;
                                    yh4Var.d = uptimeMillis;
                                } else {
                                    yh4Var.d = -1L;
                                }
                                yh4Var.a = booleanValue;
                                yh4Var.s = uptimeMillis;
                                yh4Var.invalidate();
                            }
                        }
                        mi4Var.setSubtitle(null);
                        mi4Var.setClose(ki4Var.h);
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            ((hi4) arrayList4.get(i5)).a(ki4Var.j.contains(((ii4) arrayList2.get(i5)).a), true);
                        }
                        while (i < arrayList.size()) {
                            li4 li4Var = (li4) arrayList.get(i);
                            gi4 gi4Var = (gi4) arrayList3.get(i);
                            if (!TextUtils.equals(li4Var.getText(), gi4Var.a)) {
                                li4Var.setText(gi4Var.a);
                            }
                            li4Var.setEnabled(true);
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
                        hi4 hi4Var = (hi4) obj;
                        if (hi4Var.getTag() instanceof String) {
                            hashSet.add((String) hi4Var.getTag());
                        }
                    }
                    int height2 = mi4Var.getHeight();
                    mi4Var.a(ki4Var);
                    if (mi4Var.isAttachedToWindow() && height2 > 0 && mi4Var.M == null) {
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj2 = arrayList4.get(i);
                            i++;
                            hi4 hi4Var2 = (hi4) obj2;
                            if (!hashSet.contains(hi4Var2.getTag())) {
                                hi4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = mi4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        mi4Var.K = height2;
                        mi4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        mi4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new gm(mi4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new zi2(mi4Var, (byte) 28));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(m93.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            mi4Var.P = ki4Var.b;
            mi4Var.a(ki4Var);
        }
        Runnable runnable = ki4Var.m;
        if (runnable != null && mi4Var.M == null) {
            if (mi4Var.isAttachedToWindow() && mi4Var.getHeight() != 0) {
                j34 j34Var = new j34(new boolean[1], runnable, (byte) 18);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                mi4Var.M = ofFloat3;
                ofFloat3.addUpdateListener(new gm(mi4Var, j34Var, (byte) 17));
                mi4Var.M.addListener(new zi2(j34Var, (byte) 26));
                mi4Var.M.setDuration(380L);
                mi4Var.M.setInterpolator(m93.h);
                mi4Var.M.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        return TextUtils.equals((String) htcVar.I, (String) htcVar2.I);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new mi4(i, h8cVar, context);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        return ((ki4) htcVar.H).a.equals(((ki4) htcVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
