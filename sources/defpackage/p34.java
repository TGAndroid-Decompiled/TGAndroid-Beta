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
public final class p34 extends zn9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final q34 R;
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
    public final b24 Q = new b24(this, (byte) 6);

    public p34(q34 q34Var) {
        this.R = q34Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p34.D(java.lang.String):void");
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
    public final void t(vo9 vo9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        q34 q34Var = this.R;
        b44 b44Var = q34Var.s;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ho9(-1, (int) b44Var.q1));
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
                    lmb lmbVar = (lmb) view;
                    if (this.M == null) {
                        lmbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        lmbVar.a(0, str2);
                        return;
                    } else {
                        lmbVar.b(str2, 0, null, indexOf, this.M.length());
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
            e34 e34Var = (e34) view;
            if (document == b44Var.n1) {
                e34Var.setSticker(null);
                qr2 qr2Var = e34Var.a;
                if (qr2Var == null) {
                    ShapeDrawable Z = d7c.Z(cn.M(28.0f), -1);
                    int i6 = d7c.yf;
                    b8c K = f8c.K(0.12f, i6);
                    f8c.k(e34Var, Z, K.a, -1, 2, K.d, b44Var.K0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = q34Var.getResources().getDrawable(2131231086).mutate();
                    f8c.x(e34Var, mutate, i6, b44Var.K0, PorterDuff.Mode.MULTIPLY);
                    qr2Var = new qr2(Z, mutate);
                    int M = cn.M(56.0f);
                    int M2 = cn.M(56.0f);
                    qr2Var.h = M;
                    qr2Var.n = M2;
                    int M3 = cn.M(24.0f);
                    int M4 = cn.M(24.0f);
                    qr2Var.e = M3;
                    qr2Var.f = M4;
                    qr2Var.r = true;
                    e34Var.a = qr2Var;
                }
                e34Var.setDrawable(qr2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = q34Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        e34Var.setSticker(null);
                        if (q34Var.a == 1) {
                            z2 = true;
                        }
                        e34Var.a(document, z2);
                        return;
                    }
                    e34Var.setSticker(null);
                    if (q34Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (e34Var.h != longValue) {
                        rn rnVar = e34Var.d;
                        if (rnVar != null) {
                            rnVar.o(e34Var);
                        }
                        if (longValue != 0) {
                            e34Var.b = true;
                            e34Var.h = longValue;
                            int i8 = e34Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!ml6.e(i3)) {
                                i5 = 13;
                            }
                            rn m = rn.m(i8, longValue, null, i5);
                            e34Var.d = m;
                            if (e34Var.s) {
                                m.b(e34Var);
                                return;
                            }
                            return;
                        }
                        e34Var.b = false;
                        e34Var.h = 0L;
                        e34Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                e34Var.a(null, z2);
                e34Var.setSticker(document);
            }
        } else if (i2 == 3) {
            m34 m34Var = (m34) view;
            int i9 = this.O;
            if (m34Var.b != i9) {
                m34Var.b = i9;
                xia.C(yuc.w0, m34Var.a);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        z34 z34Var;
        boolean z;
        int i2;
        q34 q34Var = this.R;
        b44 b44Var = q34Var.s;
        if (i == 0) {
            z34Var = new View(q34Var.getContext());
        } else if (i == 1) {
            Context context = q34Var.getContext();
            int i3 = b44.B1;
            z34Var = new lmb(context, true, false, b44Var.K0, false);
        } else if (i == 3) {
            Context context2 = q34Var.getContext();
            if (q34Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            yg0 yg0Var = new yg0(context2);
            frameLayout.a = yg0Var;
            frameLayout.addView(yg0Var, eff.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747782;
            } else {
                i2 = 2131747718;
            }
            textView.setText(uo6.M0(i2, null));
            frameLayout.addView(textView, eff.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            z34Var = frameLayout;
        } else if (i == 4) {
            z34 z34Var2 = new z34(b44Var, q34Var.getContext());
            b44Var.A1.add(z34Var2);
            z34Var2.e = new x24(b44Var, (byte) 2);
            z34Var = z34Var2;
        } else {
            z34Var = new e34(q34Var.getContext(), q34Var.b);
        }
        return new vo9(z34Var);
    }
}
