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
public final class j24 extends gn9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final k24 R;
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
    public final b24 Q = new b24(this, (byte) 1);

    public j24(k24 k24Var) {
        this.R = k24Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j24.D(java.lang.String):void");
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
    public final void t(co9 co9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        k24 k24Var = this.R;
        v24 v24Var = k24Var.s;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new on9(-1, (int) v24Var.q1));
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
                    mlb mlbVar = (mlb) view;
                    if (this.M == null) {
                        mlbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        mlbVar.a(0, str2);
                        return;
                    } else {
                        mlbVar.b(str2, 0, null, indexOf, this.M.length());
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
            y14 y14Var = (y14) view;
            if (document == v24Var.n1) {
                y14Var.setSticker(null);
                pq2 pq2Var = y14Var.a;
                if (pq2Var == null) {
                    ShapeDrawable Y = j6c.Y(cm.M(28.0f), -1);
                    int i6 = j6c.yf;
                    i7c K = m7c.K(0.12f, i6);
                    m7c.k(y14Var, Y, K.a, -1, 2, K.d, v24Var.K0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = k24Var.getResources().getDrawable(2131231085).mutate();
                    m7c.x(y14Var, mutate, i6, v24Var.K0, PorterDuff.Mode.MULTIPLY);
                    pq2Var = new pq2(Y, mutate);
                    int M = cm.M(56.0f);
                    int M2 = cm.M(56.0f);
                    pq2Var.h = M;
                    pq2Var.n = M2;
                    int M3 = cm.M(24.0f);
                    int M4 = cm.M(24.0f);
                    pq2Var.e = M3;
                    pq2Var.f = M4;
                    pq2Var.r = true;
                    y14Var.a = pq2Var;
                }
                y14Var.setDrawable(pq2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = k24Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        y14Var.setSticker(null);
                        if (k24Var.a == 1) {
                            z2 = true;
                        }
                        y14Var.a(document, z2);
                        return;
                    }
                    y14Var.setSticker(null);
                    if (k24Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (y14Var.h != longValue) {
                        rm rmVar = y14Var.d;
                        if (rmVar != null) {
                            rmVar.o(y14Var);
                        }
                        if (longValue != 0) {
                            y14Var.b = true;
                            y14Var.h = longValue;
                            int i8 = y14Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!fk6.e(i3)) {
                                i5 = 13;
                            }
                            rm m = rm.m(i8, longValue, null, i5);
                            y14Var.d = m;
                            if (y14Var.s) {
                                m.b(y14Var);
                                return;
                            }
                            return;
                        }
                        y14Var.b = false;
                        y14Var.h = 0L;
                        y14Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                y14Var.a(null, z2);
                y14Var.setSticker(document);
            }
        } else if (i2 == 3) {
            g24 g24Var = (g24) view;
            int i9 = this.O;
            if (g24Var.b != i9) {
                g24Var.b = i9;
                iia.C(ztc.w0, g24Var.a);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        t24 t24Var;
        boolean z;
        int i2;
        k24 k24Var = this.R;
        v24 v24Var = k24Var.s;
        if (i == 0) {
            t24Var = new View(k24Var.getContext());
        } else if (i == 1) {
            Context context = k24Var.getContext();
            int i3 = v24.B1;
            t24Var = new mlb(context, true, false, v24Var.K0, false);
        } else if (i == 3) {
            Context context2 = k24Var.getContext();
            if (k24Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            xf0 xf0Var = new xf0(context2);
            frameLayout.a = xf0Var;
            frameLayout.addView(xf0Var, zdf.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747823;
            } else {
                i2 = 2131747759;
            }
            textView.setText(on6.M0(i2, null));
            frameLayout.addView(textView, zdf.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            t24Var = frameLayout;
        } else if (i == 4) {
            t24 t24Var2 = new t24(v24Var, k24Var.getContext());
            v24Var.A1.add(t24Var2);
            t24Var2.e = new r14(v24Var, (byte) 2);
            t24Var = t24Var2;
        } else {
            t24Var = new y14(k24Var.getContext(), k24Var.b);
        }
        return new co9(t24Var);
    }
}
