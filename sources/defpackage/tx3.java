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
public final class tx3 extends aa9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final ux3 O;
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
    public final zw3 N = new zw3(this, (byte) 2);

    public tx3(ux3 ux3Var) {
        this.O = ux3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx3.D(java.lang.String):void");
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
            if (i < arrayList.size() && arrayList.get(i) == this.O.s.n1) {
                return 4;
            }
            return 2;
        }
        return 2;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        ux3 ux3Var = this.O;
        fy3 fy3Var = ux3Var.s;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ja9(-1, (int) fy3Var.r1));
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
                    q6b q6bVar = (q6b) view;
                    if (this.J == null) {
                        q6bVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        q6bVar.a(0, str2);
                        return;
                    } else {
                        q6bVar.b(str2, 0, null, indexOf, this.J.length());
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
            ix3 ix3Var = (ix3) view;
            if (document == fy3Var.o1) {
                ix3Var.setSticker(null);
                go2 go2Var = ix3Var.a;
                if (go2Var == null) {
                    ShapeDrawable b0 = brb.b0(hm.L(28.0f), -1);
                    int i6 = brb.Ef;
                    wrb K = asb.K(0.12f, i6);
                    asb.k(ix3Var, b0, K.a, -1, 2, K.d, fy3Var.J0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = ux3Var.getResources().getDrawable(2131231083).mutate();
                    asb.x(ix3Var, mutate, i6, fy3Var.J0, PorterDuff.Mode.MULTIPLY);
                    go2Var = new go2(b0, mutate);
                    int L = hm.L(56.0f);
                    int L2 = hm.L(56.0f);
                    go2Var.h = L;
                    go2Var.n = L2;
                    int L3 = hm.L(24.0f);
                    int L4 = hm.L(24.0f);
                    go2Var.e = L3;
                    go2Var.f = L4;
                    go2Var.r = true;
                    ix3Var.a = go2Var;
                }
                ix3Var.setDrawable(go2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = ux3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        ix3Var.setSticker(null);
                        if (ux3Var.a == 1) {
                            z2 = true;
                        }
                        ix3Var.a(document, z2);
                        return;
                    }
                    ix3Var.setSticker(null);
                    if (ux3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ix3Var.h != longValue) {
                        wm wmVar = ix3Var.d;
                        if (wmVar != null) {
                            wmVar.o(ix3Var);
                        }
                        if (longValue != 0) {
                            ix3Var.b = true;
                            ix3Var.h = longValue;
                            int i8 = ix3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!ga6.e(i3)) {
                                i5 = 13;
                            }
                            wm m = wm.m(i8, longValue, null, i5);
                            ix3Var.d = m;
                            if (ix3Var.w) {
                                m.b(ix3Var);
                                return;
                            }
                            return;
                        }
                        ix3Var.b = false;
                        ix3Var.h = 0L;
                        ix3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                ix3Var.a(null, z2);
                ix3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            qx3 qx3Var = (qx3) view;
            int i9 = this.L;
            if (qx3Var.b != i9) {
                qx3Var.b = i9;
                g4a.D(aec.t0, qx3Var.a);
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        dy3 dy3Var;
        boolean z;
        int i2;
        ux3 ux3Var = this.O;
        fy3 fy3Var = ux3Var.s;
        if (i == 0) {
            dy3Var = new View(ux3Var.getContext());
        } else if (i == 1) {
            Context context = ux3Var.getContext();
            int i3 = fy3.C1;
            dy3Var = new q6b(context, true, false, fy3Var.J0, false);
        } else if (i == 3) {
            Context context2 = ux3Var.getContext();
            if (ux3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            df0 df0Var = new df0(context2);
            frameLayout.a = df0Var;
            frameLayout.addView(df0Var, dve.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747912;
            } else {
                i2 = 2131747848;
            }
            textView.setText(nd6.M0(i2, null));
            frameLayout.addView(textView, dve.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            dy3Var = frameLayout;
        } else if (i == 4) {
            dy3 dy3Var2 = new dy3(fy3Var, ux3Var.getContext());
            fy3Var.B1.add(dy3Var2);
            dy3Var2.e = new ax3(fy3Var, (byte) 2);
            dy3Var = dy3Var2;
        } else {
            dy3Var = new ix3(ux3Var.getContext(), ux3Var.b);
        }
        return new xa9(dy3Var);
    }
}
