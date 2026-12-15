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
public final class pz3 extends jg9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final qz3 O;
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
    public final wy3 N = new wy3(this, (byte) 2);

    public pz3(qz3 qz3Var) {
        this.O = qz3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz3.D(java.lang.String):void");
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
    public final void t(fh9 fh9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        qz3 qz3Var = this.O;
        b04 b04Var = qz3Var.s;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new rg9(-1, (int) b04Var.n1));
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
                    sdb sdbVar = (sdb) view;
                    if (this.J == null) {
                        sdbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        sdbVar.a(0, str2);
                        return;
                    } else {
                        sdbVar.b(str2, 0, null, indexOf, this.J.length());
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
            fz3 fz3Var = (fz3) view;
            if (document == b04Var.k1) {
                fz3Var.setSticker(null);
                lp2 lp2Var = fz3Var.a;
                if (lp2Var == null) {
                    ShapeDrawable Y = eyb.Y(bm.M(28.0f), -1);
                    int i6 = eyb.yf;
                    czb K = gzb.K(0.12f, i6);
                    gzb.k(fz3Var, Y, K.a, -1, 2, K.d, b04Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = qz3Var.getResources().getDrawable(2131231085).mutate();
                    gzb.x(fz3Var, mutate, i6, b04Var.H0, PorterDuff.Mode.MULTIPLY);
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
                    fz3Var.a = lp2Var;
                }
                fz3Var.setDrawable(lp2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = qz3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        fz3Var.setSticker(null);
                        if (qz3Var.a == 1) {
                            z2 = true;
                        }
                        fz3Var.a(document, z2);
                        return;
                    }
                    fz3Var.setSticker(null);
                    if (qz3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fz3Var.h != longValue) {
                        qm qmVar = fz3Var.d;
                        if (qmVar != null) {
                            qmVar.o(fz3Var);
                        }
                        if (longValue != 0) {
                            fz3Var.b = true;
                            fz3Var.h = longValue;
                            int i8 = fz3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!ze6.e(i3)) {
                                i5 = 13;
                            }
                            qm m = qm.m(i8, longValue, null, i5);
                            fz3Var.d = m;
                            if (fz3Var.w) {
                                m.b(fz3Var);
                                return;
                            }
                            return;
                        }
                        fz3Var.b = false;
                        fz3Var.h = 0L;
                        fz3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                fz3Var.a(null, z2);
                fz3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            mz3 mz3Var = (mz3) view;
            int i9 = this.L;
            if (mz3Var.b != i9) {
                mz3Var.b = i9;
                naa.D(glc.t0, mz3Var.a);
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        zz3 zz3Var;
        boolean z;
        int i2;
        qz3 qz3Var = this.O;
        b04 b04Var = qz3Var.s;
        if (i == 0) {
            zz3Var = new View(qz3Var.getContext());
        } else if (i == 1) {
            Context context = qz3Var.getContext();
            int i3 = b04.y1;
            zz3Var = new sdb(context, true, false, b04Var.H0, false);
        } else if (i == 3) {
            Context context2 = qz3Var.getContext();
            if (qz3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            mf0 mf0Var = new mf0(context2);
            frameLayout.a = mf0Var;
            frameLayout.addView(mf0Var, j3f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747859;
            } else {
                i2 = 2131747795;
            }
            textView.setText(ii6.M0(i2, null));
            frameLayout.addView(textView, j3f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            zz3Var = frameLayout;
        } else if (i == 4) {
            zz3 zz3Var2 = new zz3(b04Var, qz3Var.getContext());
            b04Var.x1.add(zz3Var2);
            zz3Var2.e = new xy3(b04Var, (byte) 2);
            zz3Var = zz3Var2;
        } else {
            zz3Var = new fz3(qz3Var.getContext(), qz3Var.b);
        }
        return new fh9(zz3Var);
    }
}
