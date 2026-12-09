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
public final class az3 extends mf9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final bz3 O;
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
    public final ux3 N = new ux3(this, (byte) 4);

    public az3(bz3 bz3Var) {
        this.O = bz3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az3.D(java.lang.String):void");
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
    public final void t(ig9 ig9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        bz3 bz3Var = this.O;
        mz3 mz3Var = bz3Var.s;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new uf9(-1, (int) mz3Var.n1));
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
                    fcb fcbVar = (fcb) view;
                    if (this.J == null) {
                        fcbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        fcbVar.a(0, str2);
                        return;
                    } else {
                        fcbVar.b(str2, 0, null, indexOf, this.J.length());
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
            qy3 qy3Var = (qy3) view;
            if (document == mz3Var.k1) {
                qy3Var.setSticker(null);
                zo2 zo2Var = qy3Var.a;
                if (zo2Var == null) {
                    ShapeDrawable b0 = nwb.b0(bm.M(28.0f), -1);
                    int i6 = nwb.Ef;
                    hxb K = lxb.K(0.12f, i6);
                    lxb.k(qy3Var, b0, K.a, -1, 2, K.d, mz3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = bz3Var.getResources().getDrawable(2131231085).mutate();
                    lxb.x(qy3Var, mutate, i6, mz3Var.H0, PorterDuff.Mode.MULTIPLY);
                    zo2Var = new zo2(b0, mutate);
                    int M = bm.M(56.0f);
                    int M2 = bm.M(56.0f);
                    zo2Var.h = M;
                    zo2Var.n = M2;
                    int M3 = bm.M(24.0f);
                    int M4 = bm.M(24.0f);
                    zo2Var.e = M3;
                    zo2Var.f = M4;
                    zo2Var.r = true;
                    qy3Var.a = zo2Var;
                }
                qy3Var.setDrawable(zo2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = bz3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        qy3Var.setSticker(null);
                        if (bz3Var.a == 1) {
                            z2 = true;
                        }
                        qy3Var.a(document, z2);
                        return;
                    }
                    qy3Var.setSticker(null);
                    if (bz3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (qy3Var.h != longValue) {
                        qm qmVar = qy3Var.d;
                        if (qmVar != null) {
                            qmVar.o(qy3Var);
                        }
                        if (longValue != 0) {
                            qy3Var.b = true;
                            qy3Var.h = longValue;
                            int i8 = qy3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!be6.e(i3)) {
                                i5 = 13;
                            }
                            qm m = qm.m(i8, longValue, null, i5);
                            qy3Var.d = m;
                            if (qy3Var.w) {
                                m.b(qy3Var);
                                return;
                            }
                            return;
                        }
                        qy3Var.b = false;
                        qy3Var.h = 0L;
                        qy3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                qy3Var.a(null, z2);
                qy3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            xy3 xy3Var = (xy3) view;
            int i9 = this.L;
            if (xy3Var.b != i9) {
                xy3Var.b = i9;
                m9a.D(njc.t0, xy3Var.a);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        kz3 kz3Var;
        boolean z;
        int i2;
        bz3 bz3Var = this.O;
        mz3 mz3Var = bz3Var.s;
        if (i == 0) {
            kz3Var = new View(bz3Var.getContext());
        } else if (i == 1) {
            Context context = bz3Var.getContext();
            int i3 = mz3.y1;
            kz3Var = new fcb(context, true, false, mz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = bz3Var.getContext();
            if (bz3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            lf0 lf0Var = new lf0(context2);
            frameLayout.a = lf0Var;
            frameLayout.addView(lf0Var, k1f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747883;
            } else {
                i2 = 2131747819;
            }
            textView.setText(kh6.M0(i2, null));
            frameLayout.addView(textView, k1f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            kz3Var = frameLayout;
        } else if (i == 4) {
            kz3 kz3Var2 = new kz3(mz3Var, bz3Var.getContext());
            mz3Var.x1.add(kz3Var2);
            kz3Var2.e = new iy3(mz3Var, (byte) 2);
            kz3Var = kz3Var2;
        } else {
            kz3Var = new qy3(bz3Var.getContext(), bz3Var.b);
        }
        return new ig9(kz3Var);
    }
}
