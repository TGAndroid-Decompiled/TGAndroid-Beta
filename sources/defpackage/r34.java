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
import org.telegram.tgnet.TLRPC;
public final class r34 extends zo9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final s34 R;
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
    public final j24 Q = new j24(this, (byte) 5);

    public r34(s34 s34Var) {
        this.R = s34Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r34.D(java.lang.String):void");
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
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        s34 s34Var = this.R;
        d44 d44Var = s34Var.s;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new hp9(-1, (int) d44Var.q1));
            return;
        }
        boolean z2 = false;
        int i3 = 1;
        if (i2 == 1) {
            int i4 = this.H.get(i);
            if (i4 >= 0) {
                ArrayList arrayList = this.n;
                if (i4 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                    if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                        str = stickerSet.title;
                    } else {
                        str = "";
                    }
                    String str2 = str;
                    knb knbVar = (knb) view;
                    if (this.M == null) {
                        knbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        knbVar.a(0, str2);
                        return;
                    } else {
                        knbVar.b(str2, 0, null, indexOf, this.M.length());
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
            g34 g34Var = (g34) view;
            if (document == d44Var.n1) {
                g34Var.setSticker(null);
                sr2 sr2Var = g34Var.a;
                if (sr2Var == null) {
                    ShapeDrawable Z = l8c.Z(cn.M(28.0f), -1);
                    int i6 = l8c.yf;
                    j9c K = n9c.K(0.12f, i6);
                    n9c.k(g34Var, Z, K.a, -1, 2, K.d, d44Var.K0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = s34Var.getResources().getDrawable(2131231086).mutate();
                    n9c.x(g34Var, mutate, i6, d44Var.K0, PorterDuff.Mode.MULTIPLY);
                    sr2Var = new sr2(Z, mutate);
                    int M = cn.M(56.0f);
                    int M2 = cn.M(56.0f);
                    sr2Var.h = M;
                    sr2Var.n = M2;
                    int M3 = cn.M(24.0f);
                    int M4 = cn.M(24.0f);
                    sr2Var.e = M3;
                    sr2Var.f = M4;
                    sr2Var.r = true;
                    g34Var.a = sr2Var;
                }
                g34Var.setDrawable(sr2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = s34Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        g34Var.setSticker(null);
                        if (s34Var.a == 1) {
                            z2 = true;
                        }
                        g34Var.a(document, z2);
                        return;
                    }
                    g34Var.setSticker(null);
                    if (s34Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (g34Var.h != longValue) {
                        rn rnVar = g34Var.d;
                        if (rnVar != null) {
                            rnVar.o(g34Var);
                        }
                        if (longValue != 0) {
                            g34Var.b = true;
                            g34Var.h = longValue;
                            int i8 = g34Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!ol6.e(i3)) {
                                i5 = 13;
                            }
                            rn m = rn.m(i8, longValue, null, i5);
                            g34Var.d = m;
                            if (g34Var.s) {
                                m.b(g34Var);
                                return;
                            }
                            return;
                        }
                        g34Var.b = false;
                        g34Var.h = 0L;
                        g34Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                g34Var.a(null, z2);
                g34Var.setSticker(document);
            }
        } else if (i2 == 3) {
            o34 o34Var = (o34) view;
            int i9 = this.O;
            if (o34Var.b != i9) {
                o34Var.b = i9;
                xja.C(hwc.w0, o34Var.a);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        b44 b44Var;
        boolean z;
        int i2;
        s34 s34Var = this.R;
        d44 d44Var = s34Var.s;
        if (i == 0) {
            b44Var = new View(s34Var.getContext());
        } else if (i == 1) {
            Context context = s34Var.getContext();
            int i3 = d44.B1;
            b44Var = new knb(context, true, false, d44Var.K0, false);
        } else if (i == 3) {
            Context context2 = s34Var.getContext();
            if (s34Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            yg0 yg0Var = new yg0(context2);
            frameLayout.a = yg0Var;
            frameLayout.addView(yg0Var, mgf.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747779;
            } else {
                i2 = 2131747715;
            }
            textView.setText(xo6.M0(i2, null));
            frameLayout.addView(textView, mgf.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            b44Var = frameLayout;
        } else if (i == 4) {
            b44 b44Var2 = new b44(d44Var, s34Var.getContext());
            d44Var.A1.add(b44Var2);
            b44Var2.e = new z24(d44Var, (byte) 2);
            b44Var = b44Var2;
        } else {
            b44Var = new g34(s34Var.getContext(), s34Var.b);
        }
        return new vp9(b44Var);
    }
}
