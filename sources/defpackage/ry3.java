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
public final class ry3 extends sc9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final sy3 O;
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
    public final yx3 N = new yx3(this, (byte) 2);

    public ry3(sy3 sy3Var) {
        this.O = sy3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry3.D(java.lang.String):void");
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
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        sy3 sy3Var = this.O;
        dz3 dz3Var = sy3Var.s;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new bd9(-1, (int) dz3Var.n1));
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
                    o9b o9bVar = (o9b) view;
                    if (this.J == null) {
                        o9bVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        o9bVar.a(0, str2);
                        return;
                    } else {
                        o9bVar.b(str2, 0, null, indexOf, this.J.length());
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
            hy3 hy3Var = (hy3) view;
            if (document == dz3Var.k1) {
                hy3Var.setSticker(null);
                qo2 qo2Var = hy3Var.a;
                if (qo2Var == null) {
                    ShapeDrawable b0 = wtb.b0(pl.M(28.0f), -1);
                    int i6 = wtb.Ef;
                    qub K = uub.K(0.12f, i6);
                    uub.k(hy3Var, b0, K.a, -1, 2, K.d, dz3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = sy3Var.getResources().getDrawable(2131231085).mutate();
                    uub.x(hy3Var, mutate, i6, dz3Var.H0, PorterDuff.Mode.MULTIPLY);
                    qo2Var = new qo2(b0, mutate);
                    int M = pl.M(56.0f);
                    int M2 = pl.M(56.0f);
                    qo2Var.h = M;
                    qo2Var.n = M2;
                    int M3 = pl.M(24.0f);
                    int M4 = pl.M(24.0f);
                    qo2Var.e = M3;
                    qo2Var.f = M4;
                    qo2Var.r = true;
                    hy3Var.a = qo2Var;
                }
                hy3Var.setDrawable(qo2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = sy3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        hy3Var.setSticker(null);
                        if (sy3Var.a == 1) {
                            z2 = true;
                        }
                        hy3Var.a(document, z2);
                        return;
                    }
                    hy3Var.setSticker(null);
                    if (sy3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (hy3Var.h != longValue) {
                        em emVar = hy3Var.d;
                        if (emVar != null) {
                            emVar.o(hy3Var);
                        }
                        if (longValue != 0) {
                            hy3Var.b = true;
                            hy3Var.h = longValue;
                            int i8 = hy3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!hc6.e(i3)) {
                                i5 = 13;
                            }
                            em m = em.m(i8, longValue, null, i5);
                            hy3Var.d = m;
                            if (hy3Var.w) {
                                m.b(hy3Var);
                                return;
                            }
                            return;
                        }
                        hy3Var.b = false;
                        hy3Var.h = 0L;
                        hy3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                hy3Var.a(null, z2);
                hy3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            oy3 oy3Var = (oy3) view;
            int i9 = this.L;
            if (oy3Var.b != i9) {
                oy3Var.b = i9;
                y6a.D(ygc.t0, oy3Var.a);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        bz3 bz3Var;
        boolean z;
        int i2;
        sy3 sy3Var = this.O;
        dz3 dz3Var = sy3Var.s;
        if (i == 0) {
            bz3Var = new View(sy3Var.getContext());
        } else if (i == 1) {
            Context context = sy3Var.getContext();
            int i3 = dz3.y1;
            bz3Var = new o9b(context, true, false, dz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = sy3Var.getContext();
            if (sy3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            bf0 bf0Var = new bf0(context2);
            frameLayout.a = bf0Var;
            frameLayout.addView(bf0Var, sye.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747931;
            } else {
                i2 = 2131747867;
            }
            textView.setText(qf6.M0(i2, null));
            frameLayout.addView(textView, sye.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            bz3Var = frameLayout;
        } else if (i == 4) {
            bz3 bz3Var2 = new bz3(dz3Var, sy3Var.getContext());
            dz3Var.x1.add(bz3Var2);
            bz3Var2.e = new zx3(dz3Var, (byte) 2);
            bz3Var = bz3Var2;
        } else {
            bz3Var = new hy3(sy3Var.getContext(), sy3Var.b);
        }
        return new pd9(bz3Var);
    }
}
