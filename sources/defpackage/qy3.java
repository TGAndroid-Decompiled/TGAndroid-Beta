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
public final class qy3 extends rc9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final ry3 O;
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
    public final xx3 N = new xx3(this, (byte) 2);

    public qy3(ry3 ry3Var) {
        this.O = ry3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy3.D(java.lang.String):void");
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
    public final void t(od9 od9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        ry3 ry3Var = this.O;
        cz3 cz3Var = ry3Var.s;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ad9(-1, (int) cz3Var.n1));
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
                    n9b n9bVar = (n9b) view;
                    if (this.J == null) {
                        n9bVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        n9bVar.a(0, str2);
                        return;
                    } else {
                        n9bVar.b(str2, 0, null, indexOf, this.J.length());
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
            gy3 gy3Var = (gy3) view;
            if (document == cz3Var.k1) {
                gy3Var.setSticker(null);
                po2 po2Var = gy3Var.a;
                if (po2Var == null) {
                    ShapeDrawable b0 = wtb.b0(ol.M(28.0f), -1);
                    int i6 = wtb.Ef;
                    qub K = uub.K(0.12f, i6);
                    uub.k(gy3Var, b0, K.a, -1, 2, K.d, cz3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = ry3Var.getResources().getDrawable(2131231085).mutate();
                    uub.x(gy3Var, mutate, i6, cz3Var.H0, PorterDuff.Mode.MULTIPLY);
                    po2Var = new po2(b0, mutate);
                    int M = ol.M(56.0f);
                    int M2 = ol.M(56.0f);
                    po2Var.h = M;
                    po2Var.n = M2;
                    int M3 = ol.M(24.0f);
                    int M4 = ol.M(24.0f);
                    po2Var.e = M3;
                    po2Var.f = M4;
                    po2Var.r = true;
                    gy3Var.a = po2Var;
                }
                gy3Var.setDrawable(po2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = ry3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        gy3Var.setSticker(null);
                        if (ry3Var.a == 1) {
                            z2 = true;
                        }
                        gy3Var.a(document, z2);
                        return;
                    }
                    gy3Var.setSticker(null);
                    if (ry3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (gy3Var.h != longValue) {
                        dm dmVar = gy3Var.d;
                        if (dmVar != null) {
                            dmVar.o(gy3Var);
                        }
                        if (longValue != 0) {
                            gy3Var.b = true;
                            gy3Var.h = longValue;
                            int i8 = gy3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!fc6.e(i3)) {
                                i5 = 13;
                            }
                            dm m = dm.m(i8, longValue, null, i5);
                            gy3Var.d = m;
                            if (gy3Var.w) {
                                m.b(gy3Var);
                                return;
                            }
                            return;
                        }
                        gy3Var.b = false;
                        gy3Var.h = 0L;
                        gy3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                gy3Var.a(null, z2);
                gy3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            ny3 ny3Var = (ny3) view;
            int i9 = this.L;
            if (ny3Var.b != i9) {
                ny3Var.b = i9;
                x6a.D(xgc.t0, ny3Var.a);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        az3 az3Var;
        boolean z;
        int i2;
        ry3 ry3Var = this.O;
        cz3 cz3Var = ry3Var.s;
        if (i == 0) {
            az3Var = new View(ry3Var.getContext());
        } else if (i == 1) {
            Context context = ry3Var.getContext();
            int i3 = cz3.y1;
            az3Var = new n9b(context, true, false, cz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = ry3Var.getContext();
            if (ry3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            af0 af0Var = new af0(context2);
            frameLayout.a = af0Var;
            frameLayout.addView(af0Var, sye.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747931;
            } else {
                i2 = 2131747867;
            }
            textView.setText(of6.M0(i2, null));
            frameLayout.addView(textView, sye.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            az3Var = frameLayout;
        } else if (i == 4) {
            az3 az3Var2 = new az3(cz3Var, ry3Var.getContext());
            cz3Var.x1.add(az3Var2);
            az3Var2.e = new yx3(cz3Var, (byte) 2);
            az3Var = az3Var2;
        } else {
            az3Var = new gy3(ry3Var.getContext(), ry3Var.b);
        }
        return new od9(az3Var);
    }
}
