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
public final class sy3 extends yd9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final ty3 O;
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
    public final zx3 N = new zx3(this, (byte) 2);

    public sy3(ty3 ty3Var) {
        this.O = ty3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sy3.D(java.lang.String):void");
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
    public final void t(ue9 ue9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        ty3 ty3Var = this.O;
        ez3 ez3Var = ty3Var.s;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ge9(-1, (int) ez3Var.n1));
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
                    bbb bbbVar = (bbb) view;
                    if (this.J == null) {
                        bbbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        bbbVar.a(0, str2);
                        return;
                    } else {
                        bbbVar.b(str2, 0, null, indexOf, this.J.length());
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
            iy3 iy3Var = (iy3) view;
            if (document == ez3Var.k1) {
                iy3Var.setSticker(null);
                qo2 qo2Var = iy3Var.a;
                if (qo2Var == null) {
                    ShapeDrawable b0 = lvb.b0(pl.M(28.0f), -1);
                    int i6 = lvb.Ef;
                    fwb K = jwb.K(0.12f, i6);
                    jwb.k(iy3Var, b0, K.a, -1, 2, K.d, ez3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = ty3Var.getResources().getDrawable(2131231085).mutate();
                    jwb.x(iy3Var, mutate, i6, ez3Var.H0, PorterDuff.Mode.MULTIPLY);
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
                    iy3Var.a = qo2Var;
                }
                iy3Var.setDrawable(qo2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = ty3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        iy3Var.setSticker(null);
                        if (ty3Var.a == 1) {
                            z2 = true;
                        }
                        iy3Var.a(document, z2);
                        return;
                    }
                    iy3Var.setSticker(null);
                    if (ty3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (iy3Var.h != longValue) {
                        em emVar = iy3Var.d;
                        if (emVar != null) {
                            emVar.o(iy3Var);
                        }
                        if (longValue != 0) {
                            iy3Var.b = true;
                            iy3Var.h = longValue;
                            int i8 = iy3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!rc6.e(i3)) {
                                i5 = 13;
                            }
                            em m = em.m(i8, longValue, null, i5);
                            iy3Var.d = m;
                            if (iy3Var.w) {
                                m.b(iy3Var);
                                return;
                            }
                            return;
                        }
                        iy3Var.b = false;
                        iy3Var.h = 0L;
                        iy3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                iy3Var.a(null, z2);
                iy3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            py3 py3Var = (py3) view;
            int i9 = this.L;
            if (py3Var.b != i9) {
                py3Var.b = i9;
                g8a.D(nic.t0, py3Var.a);
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        cz3 cz3Var;
        boolean z;
        int i2;
        ty3 ty3Var = this.O;
        ez3 ez3Var = ty3Var.s;
        if (i == 0) {
            cz3Var = new View(ty3Var.getContext());
        } else if (i == 1) {
            Context context = ty3Var.getContext();
            int i3 = ez3.y1;
            cz3Var = new bbb(context, true, false, ez3Var.H0, false);
        } else if (i == 3) {
            Context context2 = ty3Var.getContext();
            if (ty3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            bf0 bf0Var = new bf0(context2);
            frameLayout.a = bf0Var;
            frameLayout.addView(bf0Var, j0f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747891;
            } else {
                i2 = 2131747827;
            }
            textView.setText(ag6.M0(i2, null));
            frameLayout.addView(textView, j0f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            cz3Var = frameLayout;
        } else if (i == 4) {
            cz3 cz3Var2 = new cz3(ez3Var, ty3Var.getContext());
            ez3Var.x1.add(cz3Var2);
            cz3Var2.e = new ay3(ez3Var, (byte) 2);
            cz3Var = cz3Var2;
        } else {
            cz3Var = new iy3(ty3Var.getContext(), ty3Var.b);
        }
        return new ue9(cz3Var);
    }
}
