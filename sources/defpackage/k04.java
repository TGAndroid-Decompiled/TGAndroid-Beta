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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k04 extends gh9 {
    public final yac I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final l04 R;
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
    public final xy3 Q = new xy3(this, (byte) 6);

    public k04(l04 l04Var) {
        this.R = l04Var;
        ?? tLObject = new TLObject();
        this.I = tLObject;
        tLObject.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k04.D(java.lang.String):void");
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
    public final void t(ci9 ci9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        l04 l04Var = this.R;
        w04 w04Var = l04Var.s;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new oh9(-1, (int) w04Var.q1));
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
                    odb odbVar = (odb) view;
                    if (this.M == null) {
                        odbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        odbVar.a(0, str2);
                        return;
                    } else {
                        odbVar.b(str2, 0, null, indexOf, this.M.length());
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
            a04 a04Var = (a04) view;
            if (document == w04Var.n1) {
                a04Var.setSticker(null);
                wo2 wo2Var = a04Var.a;
                if (wo2Var == null) {
                    ShapeDrawable Z = yle.Z(nm.M(28.0f), -1);
                    int i6 = yle.yf;
                    wme K = ane.K(0.12f, i6);
                    ane.k(a04Var, Z, K.a, -1, 2, K.d, w04Var.K0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = l04Var.getResources().getDrawable(2131231086).mutate();
                    ane.x(a04Var, mutate, i6, w04Var.K0, PorterDuff.Mode.MULTIPLY);
                    wo2Var = new wo2(Z, mutate);
                    int M = nm.M(56.0f);
                    int M2 = nm.M(56.0f);
                    wo2Var.h = M;
                    wo2Var.n = M2;
                    int M3 = nm.M(24.0f);
                    int M4 = nm.M(24.0f);
                    wo2Var.e = M3;
                    wo2Var.f = M4;
                    wo2Var.r = true;
                    a04Var.a = wo2Var;
                }
                a04Var.setDrawable(wo2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = l04Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        a04Var.setSticker(null);
                        if (l04Var.a == 1) {
                            z2 = true;
                        }
                        a04Var.a(document, z2);
                        return;
                    }
                    a04Var.setSticker(null);
                    if (l04Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a04Var.h != longValue) {
                        cn cnVar = a04Var.d;
                        if (cnVar != null) {
                            cnVar.o(a04Var);
                        }
                        if (longValue != 0) {
                            a04Var.b = true;
                            a04Var.h = longValue;
                            int i8 = a04Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!tuh.e(i3)) {
                                i5 = 13;
                            }
                            cn m = cn.m(i8, longValue, null, i5);
                            a04Var.d = m;
                            if (a04Var.s) {
                                m.b(a04Var);
                                return;
                            }
                            return;
                        }
                        a04Var.b = false;
                        a04Var.h = 0L;
                        a04Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                a04Var.a(null, z2);
                a04Var.setSticker(document);
            }
        } else if (i2 == 3) {
            h04 h04Var = (h04) view;
            int i9 = this.O;
            if (h04Var.b != i9) {
                h04Var.b = i9;
                qba.C(t9f.w0, h04Var.a);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        u04 u04Var;
        boolean z;
        int i2;
        l04 l04Var = this.R;
        w04 w04Var = l04Var.s;
        if (i == 0) {
            u04Var = new View(l04Var.getContext());
        } else if (i == 1) {
            Context context = l04Var.getContext();
            int i3 = w04.B1;
            u04Var = new odb(context, true, false, w04Var.K0, false);
        } else if (i == 3) {
            Context context2 = l04Var.getContext();
            if (l04Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            cg0 cg0Var = new cg0(context2);
            frameLayout.a = cg0Var;
            frameLayout.addView(cg0Var, euh.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747749;
            } else {
                i2 = 2131747685;
            }
            textView.setText(fj6.M0(i2, null));
            frameLayout.addView(textView, euh.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            u04Var = frameLayout;
        } else if (i == 4) {
            u04 u04Var2 = new u04(w04Var, l04Var.getContext());
            w04Var.A1.add(u04Var2);
            u04Var2.e = new tz3(w04Var, (byte) 2);
            u04Var = u04Var2;
        } else {
            u04Var = new a04(l04Var.getContext(), l04Var.b);
        }
        return new ci9(u04Var);
    }
}
