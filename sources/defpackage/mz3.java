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
public final class mz3 extends fg9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final nz3 O;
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
    public final SparseIntArray E = new SparseIntArray();
    public final HashSet M = new HashSet();
    public final ty3 N = new ty3(this, (byte) 2);

    public mz3(nz3 nz3Var) {
        this.O = nz3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz3.D(java.lang.String):void");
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
        if (this.E.get(i, -1) >= 0) {
            return 1;
        }
        if (i >= 0) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size() && arrayList.get(i) == this.O.s.j1) {
                return 4;
            }
            return 2;
        }
        return 2;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        nz3 nz3Var = this.O;
        yz3 yz3Var = nz3Var.s;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ng9(-1, (int) yz3Var.n1));
            return;
        }
        boolean z2 = false;
        int i3 = 1;
        if (i2 == 1) {
            int i4 = this.E.get(i);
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
                    odb odbVar = (odb) view;
                    if (this.J == null) {
                        odbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        odbVar.a(0, str2);
                        return;
                    } else {
                        odbVar.b(str2, 0, null, indexOf, this.J.length());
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
            cz3 cz3Var = (cz3) view;
            if (document == yz3Var.k1) {
                cz3Var.setSticker(null);
                lp2 lp2Var = cz3Var.a;
                if (lp2Var == null) {
                    ShapeDrawable Y = vxb.Y(bm.M(28.0f), -1);
                    int i6 = vxb.yf;
                    tyb K = xyb.K(0.12f, i6);
                    xyb.k(cz3Var, Y, K.a, -1, 2, K.d, yz3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = nz3Var.getResources().getDrawable(2131231085).mutate();
                    xyb.x(cz3Var, mutate, i6, yz3Var.H0, PorterDuff.Mode.MULTIPLY);
                    lp2Var = new lp2(Y, mutate);
                    int M = bm.M(56.0f);
                    int M2 = bm.M(56.0f);
                    lp2Var.h = M;
                    lp2Var.n = M2;
                    int M3 = bm.M(24.0f);
                    int M4 = bm.M(24.0f);
                    lp2Var.e = M3;
                    lp2Var.f = M4;
                    lp2Var.r = true;
                    cz3Var.a = lp2Var;
                }
                cz3Var.setDrawable(lp2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = nz3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        cz3Var.setSticker(null);
                        if (nz3Var.a == 1) {
                            z2 = true;
                        }
                        cz3Var.a(document, z2);
                        return;
                    }
                    cz3Var.setSticker(null);
                    if (nz3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (cz3Var.h != longValue) {
                        qm qmVar = cz3Var.d;
                        if (qmVar != null) {
                            qmVar.o(cz3Var);
                        }
                        if (longValue != 0) {
                            cz3Var.b = true;
                            cz3Var.h = longValue;
                            int i8 = cz3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!we6.e(i3)) {
                                i5 = 13;
                            }
                            qm m = qm.m(i8, longValue, null, i5);
                            cz3Var.d = m;
                            if (cz3Var.w) {
                                m.b(cz3Var);
                                return;
                            }
                            return;
                        }
                        cz3Var.b = false;
                        cz3Var.h = 0L;
                        cz3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                cz3Var.a(null, z2);
                cz3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            jz3 jz3Var = (jz3) view;
            int i9 = this.L;
            if (jz3Var.b != i9) {
                jz3Var.b = i9;
                jaa.D(wkc.t0, jz3Var.a);
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        wz3 wz3Var;
        boolean z;
        int i2;
        nz3 nz3Var = this.O;
        yz3 yz3Var = nz3Var.s;
        if (i == 0) {
            wz3Var = new View(nz3Var.getContext());
        } else if (i == 1) {
            Context context = nz3Var.getContext();
            int i3 = yz3.y1;
            wz3Var = new odb(context, true, false, yz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = nz3Var.getContext();
            if (nz3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            mf0 mf0Var = new mf0(context2);
            frameLayout.a = mf0Var;
            frameLayout.addView(mf0Var, x2f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747859;
            } else {
                i2 = 2131747795;
            }
            textView.setText(fi6.M0(i2, null));
            frameLayout.addView(textView, x2f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            wz3Var = frameLayout;
        } else if (i == 4) {
            wz3 wz3Var2 = new wz3(yz3Var, nz3Var.getContext());
            yz3Var.x1.add(wz3Var2);
            wz3Var2.e = new uy3(yz3Var, (byte) 2);
            wz3Var = wz3Var2;
        } else {
            wz3Var = new cz3(nz3Var.getContext(), nz3Var.b);
        }
        return new bh9(wz3Var);
    }
}
