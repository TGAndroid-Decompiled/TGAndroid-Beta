package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ty3 extends vb9 {
    public final c7c I;
    public hpd J;
    public hpd K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final uy3 R;
    public int c;
    public boolean x;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public int y = 0;
    public final SparseIntArray H = new SparseIntArray();
    public final HashSet P = new HashSet();
    public final xx3 Q = new xx3(this, (byte) 3);

    public ty3(uy3 uy3Var) {
        this.R = uy3Var;
        ?? tLObject = new TLObject();
        this.I = tLObject;
        tLObject.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty3.D(java.lang.String):void");
    }

    @Override
    public final int b() {
        return this.y;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.x && i == this.y - 1) {
            return 3;
        }
        if (this.H.get(i, -1) >= 0) {
            return 1;
        }
        if (i >= 0) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size() && arrayList.get(i) == this.R.s.m1) {
                return 4;
            }
            return 2;
        }
        return 2;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        rzc rzcVar;
        uy3 uy3Var = this.R;
        fz3 fz3Var = uy3Var.s;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new dc9(-1, (int) fz3Var.q1));
            return;
        }
        boolean z2 = false;
        int i3 = 1;
        if (i2 == 1) {
            int i4 = this.H.get(i);
            if (i4 >= 0) {
                ArrayList arrayList = this.n;
                if (i4 < arrayList.size()) {
                    dpd dpdVar = (dpd) arrayList.get(i4);
                    if (dpdVar != null && (rzcVar = dpdVar.set) != null) {
                        str = rzcVar.title;
                    } else {
                        str = "";
                    }
                    String str2 = str;
                    n6b n6bVar = (n6b) view;
                    if (this.M == null) {
                        n6bVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        n6bVar.a(0, str2);
                        return;
                    } else {
                        n6bVar.b(str2, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        int i5 = 3;
        if (i2 == 2) {
            ArrayList arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                document = null;
            } else {
                document = (TLRPC.Document) arrayList2.get(i);
            }
            jy3 jy3Var = (jy3) view;
            if (document == fz3Var.n1) {
                jy3Var.setSticker(null);
                in2 in2Var = jy3Var.a;
                if (in2Var == null) {
                    ShapeDrawable Z = ave.Z(pm.M(28.0f), -1);
                    int i6 = ave.yf;
                    xve K = bwe.K(0.12f, i6);
                    bwe.k(jy3Var, Z, K.a, -1, 2, K.d, fz3Var.K0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = uy3Var.getResources().getDrawable(2131231086).mutate();
                    bwe.x(jy3Var, mutate, i6, fz3Var.K0, PorterDuff.Mode.MULTIPLY);
                    in2Var = new in2(Z, mutate);
                    int M = pm.M(56.0f);
                    int M2 = pm.M(56.0f);
                    in2Var.h = M;
                    in2Var.n = M2;
                    int M3 = pm.M(24.0f);
                    int M4 = pm.M(24.0f);
                    in2Var.e = M3;
                    in2Var.f = M4;
                    in2Var.r = true;
                    jy3Var.a = in2Var;
                }
                jy3Var.setDrawable(in2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = uy3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        jy3Var.setSticker(null);
                        if (uy3Var.a == 1) {
                            z2 = true;
                        }
                        jy3Var.a(document, z2);
                        return;
                    }
                    jy3Var.setSticker(null);
                    if (uy3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (jy3Var.h != longValue) {
                        en enVar = jy3Var.d;
                        if (enVar != null) {
                            enVar.o(jy3Var);
                        }
                        if (longValue != 0) {
                            jy3Var.b = true;
                            jy3Var.h = longValue;
                            int i8 = jy3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!a3i.e(i3)) {
                                i5 = 13;
                            }
                            en m = en.m(i8, longValue, null, i5);
                            jy3Var.d = m;
                            if (jy3Var.s) {
                                m.b(jy3Var);
                                return;
                            }
                            return;
                        }
                        jy3Var.b = false;
                        jy3Var.h = 0L;
                        jy3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                jy3Var.a(null, z2);
                jy3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            qy3 qy3Var = (qy3) view;
            int i9 = this.O;
            if (qy3Var.b != i9) {
                qy3Var.b = i9;
                q5a.C(zhf.w0, qy3Var.a);
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        dz3 dz3Var;
        boolean z;
        int i2;
        uy3 uy3Var = this.R;
        fz3 fz3Var = uy3Var.s;
        if (i == 0) {
            dz3Var = new View(uy3Var.getContext());
        } else if (i == 1) {
            Context context = uy3Var.getContext();
            int i3 = fz3.B1;
            dz3Var = new n6b(context, true, false, fz3Var.K0, false);
        } else if (i == 3) {
            Context context2 = uy3Var.getContext();
            if (uy3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            wf0 wf0Var = new wf0(context2);
            frameLayout.a = wf0Var;
            frameLayout.addView(wf0Var, g2i.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747749;
            } else {
                i2 = 2131747685;
            }
            textView.setText(rf6.M0(i2, null));
            frameLayout.addView(textView, g2i.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            dz3Var = frameLayout;
        } else if (i == 4) {
            dz3 dz3Var2 = new dz3(fz3Var, uy3Var.getContext());
            fz3Var.A1.add(dz3Var2);
            dz3Var2.e = new cy3(fz3Var, (byte) 2);
            dz3Var = dz3Var2;
        } else {
            dz3Var = new jy3(uy3Var.getContext(), uy3Var.b);
        }
        return new rc9(dz3Var);
    }
}
