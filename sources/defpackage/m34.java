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
public final class m34 extends to9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final n34 R;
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
    public final g24 Q = new g24(this, (byte) 4);

    public m34(n34 n34Var) {
        this.R = n34Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m34.D(java.lang.String):void");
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
    public final void t(pp9 pp9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        n34 n34Var = this.R;
        y34 y34Var = n34Var.s;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new bp9(-1, (int) y34Var.q1));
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
                    dnb dnbVar = (dnb) view;
                    if (this.M == null) {
                        dnbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        dnbVar.a(0, str2);
                        return;
                    } else {
                        dnbVar.b(str2, 0, null, indexOf, this.M.length());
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
            b34 b34Var = (b34) view;
            if (document == y34Var.n1) {
                b34Var.setSticker(null);
                kr2 kr2Var = b34Var.a;
                if (kr2Var == null) {
                    ShapeDrawable Z = ord.Z(an.M(28.0f), -1);
                    int i6 = ord.yf;
                    msd K = qsd.K(0.12f, i6);
                    qsd.k(b34Var, Z, K.a, -1, 2, K.d, y34Var.K0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = n34Var.getResources().getDrawable(2131231086).mutate();
                    qsd.x(b34Var, mutate, i6, y34Var.K0, PorterDuff.Mode.MULTIPLY);
                    kr2Var = new kr2(Z, mutate);
                    int M = an.M(56.0f);
                    int M2 = an.M(56.0f);
                    kr2Var.h = M;
                    kr2Var.n = M2;
                    int M3 = an.M(24.0f);
                    int M4 = an.M(24.0f);
                    kr2Var.e = M3;
                    kr2Var.f = M4;
                    kr2Var.r = true;
                    b34Var.a = kr2Var;
                }
                b34Var.setDrawable(kr2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = n34Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        b34Var.setSticker(null);
                        if (n34Var.a == 1) {
                            z2 = true;
                        }
                        b34Var.a(document, z2);
                        return;
                    }
                    b34Var.setSticker(null);
                    if (n34Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (b34Var.h != longValue) {
                        pn pnVar = b34Var.d;
                        if (pnVar != null) {
                            pnVar.o(b34Var);
                        }
                        if (longValue != 0) {
                            b34Var.b = true;
                            b34Var.h = longValue;
                            int i8 = b34Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!il6.e(i3)) {
                                i5 = 13;
                            }
                            pn m = pn.m(i8, longValue, null, i5);
                            b34Var.d = m;
                            if (b34Var.s) {
                                m.b(b34Var);
                                return;
                            }
                            return;
                        }
                        b34Var.b = false;
                        b34Var.h = 0L;
                        b34Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                b34Var.a(null, z2);
                b34Var.setSticker(document);
            }
        } else if (i2 == 3) {
            j34 j34Var = (j34) view;
            int i9 = this.O;
            if (j34Var.b != i9) {
                j34Var.b = i9;
                pja.C(mfe.w0, j34Var.a);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        w34 w34Var;
        boolean z;
        int i2;
        n34 n34Var = this.R;
        y34 y34Var = n34Var.s;
        if (i == 0) {
            w34Var = new View(n34Var.getContext());
        } else if (i == 1) {
            Context context = n34Var.getContext();
            int i3 = y34.B1;
            w34Var = new dnb(context, true, false, y34Var.K0, false);
        } else if (i == 3) {
            Context context2 = n34Var.getContext();
            if (n34Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            vg0 vg0Var = new vg0(context2);
            frameLayout.a = vg0Var;
            frameLayout.addView(vg0Var, tzg.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747782;
            } else {
                i2 = 2131747718;
            }
            textView.setText(qo6.M0(i2, null));
            frameLayout.addView(textView, tzg.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            w34Var = frameLayout;
        } else if (i == 4) {
            w34 w34Var2 = new w34(y34Var, n34Var.getContext());
            y34Var.A1.add(w34Var2);
            w34Var2.e = new u24(y34Var, (byte) 2);
            w34Var = w34Var2;
        } else {
            w34Var = new b34(n34Var.getContext(), n34Var.b);
        }
        return new pp9(w34Var);
    }
}
