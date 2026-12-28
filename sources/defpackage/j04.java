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
public final class j04 extends of9 {
    public final h8c I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final k04 R;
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
    public final wy3 Q = new wy3(this, (byte) 6);

    public j04(k04 k04Var) {
        this.R = k04Var;
        ?? tLObject = new TLObject();
        this.I = tLObject;
        tLObject.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j04.D(java.lang.String):void");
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
    public final void t(kg9 kg9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        k04 k04Var = this.R;
        v04 v04Var = k04Var.s;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new wf9(-1, (int) v04Var.q1));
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
                    vbb vbbVar = (vbb) view;
                    if (this.M == null) {
                        vbbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        vbbVar.a(0, str2);
                        return;
                    } else {
                        vbbVar.b(str2, 0, null, indexOf, this.M.length());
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
            zz3 zz3Var = (zz3) view;
            if (document == v04Var.n1) {
                zz3Var.setSticker(null);
                vo2 vo2Var = zz3Var.a;
                if (vo2Var == null) {
                    ShapeDrawable Z = aje.Z(nm.M(28.0f), -1);
                    int i6 = aje.yf;
                    yje K = cke.K(0.12f, i6);
                    cke.k(zz3Var, Z, K.a, -1, 2, K.d, v04Var.K0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = k04Var.getResources().getDrawable(2131231086).mutate();
                    cke.x(zz3Var, mutate, i6, v04Var.K0, PorterDuff.Mode.MULTIPLY);
                    vo2Var = new vo2(Z, mutate);
                    int M = nm.M(56.0f);
                    int M2 = nm.M(56.0f);
                    vo2Var.h = M;
                    vo2Var.n = M2;
                    int M3 = nm.M(24.0f);
                    int M4 = nm.M(24.0f);
                    vo2Var.e = M3;
                    vo2Var.f = M4;
                    vo2Var.r = true;
                    zz3Var.a = vo2Var;
                }
                zz3Var.setDrawable(vo2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = k04Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        zz3Var.setSticker(null);
                        if (k04Var.a == 1) {
                            z2 = true;
                        }
                        zz3Var.a(document, z2);
                        return;
                    }
                    zz3Var.setSticker(null);
                    if (k04Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zz3Var.h != longValue) {
                        cn cnVar = zz3Var.d;
                        if (cnVar != null) {
                            cnVar.o(zz3Var);
                        }
                        if (longValue != 0) {
                            zz3Var.b = true;
                            zz3Var.h = longValue;
                            int i8 = zz3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!crh.e(i3)) {
                                i5 = 13;
                            }
                            cn m = cn.m(i8, longValue, null, i5);
                            zz3Var.d = m;
                            if (zz3Var.s) {
                                m.b(zz3Var);
                                return;
                            }
                            return;
                        }
                        zz3Var.b = false;
                        zz3Var.h = 0L;
                        zz3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                zz3Var.a(null, z2);
                zz3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            g04 g04Var = (g04) view;
            int i9 = this.O;
            if (g04Var.b != i9) {
                g04Var.b = i9;
                v9a.C(b6f.w0, g04Var.a);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        t04 t04Var;
        boolean z;
        int i2;
        k04 k04Var = this.R;
        v04 v04Var = k04Var.s;
        if (i == 0) {
            t04Var = new View(k04Var.getContext());
        } else if (i == 1) {
            Context context = k04Var.getContext();
            int i3 = v04.B1;
            t04Var = new vbb(context, true, false, v04Var.K0, false);
        } else if (i == 3) {
            Context context2 = k04Var.getContext();
            if (k04Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            cg0 cg0Var = new cg0(context2);
            frameLayout.a = cg0Var;
            frameLayout.addView(cg0Var, nqh.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747782;
            } else {
                i2 = 2131747718;
            }
            textView.setText(ki6.M0(i2, null));
            frameLayout.addView(textView, nqh.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            t04Var = frameLayout;
        } else if (i == 4) {
            t04 t04Var2 = new t04(v04Var, k04Var.getContext());
            v04Var.A1.add(t04Var2);
            t04Var2.e = new sz3(v04Var, (byte) 2);
            t04Var = t04Var2;
        } else {
            t04Var = new zz3(k04Var.getContext(), k04Var.b);
        }
        return new kg9(t04Var);
    }
}
