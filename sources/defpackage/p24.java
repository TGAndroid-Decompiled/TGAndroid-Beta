package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p24 extends k99 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final x24 w;

    public p24(x24 x24Var, Context context) {
        this.w = x24Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return na9Var.a instanceof l99;
    }

    public final int E(Object obj) {
        Integer num = (Integer) this.f.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int F(int i) {
        int indexOf;
        int i2;
        x24 x24Var = this.w;
        ArrayList arrayList = x24Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = x24Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = gl.q.x;
                }
                this.d = measuredWidth / gl.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = x24Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return x24Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return x24Var.G1;
                    }
                    return x24Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = x24Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = x24Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = x24Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p24.G():void");
    }

    @Override
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 4;
        }
        Object obj = this.h.get(i);
        if (obj != null) {
            if (obj instanceof TLRPC.Document) {
                if (obj instanceof TLRPC.TL_documentEmpty) {
                    return 7;
                }
                return 0;
            } else if (obj instanceof String) {
                if ("trend1".equals(obj)) {
                    return 5;
                }
                if ("trend2".equals(obj)) {
                    return 6;
                }
                return 3;
            } else {
                return 2;
            }
        }
        return 1;
    }

    @Override
    public final void f() {
        G();
        super.f();
    }

    @Override
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        x24 x24Var = this.w;
        int i4 = x24Var.d1;
        int i5 = na9Var.f;
        View view = na9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            j6b j6bVar = (j6b) view;
                            if (ot6.d0(i4).s0) {
                                i3 = 2131750789;
                            } else {
                                i3 = 2131750790;
                            }
                            j6bVar.b(sc6.M0(i3, null), 2131232104, sc6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    g6b g6bVar = (g6b) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    g6bVar.setIsLast(z);
                    return;
                }
                j6b j6bVar2 = (j6b) view;
                j6bVar2.setHeaderOnClick(null);
                if (i == x24Var.g1) {
                    if (x24Var.h1 && x24Var.i1 == null) {
                        i2 = 0;
                    } else if (x24Var.i1 != null) {
                        i2 = 2131232245;
                    } else {
                        i2 = 2131232104;
                    }
                    if (x24Var.K1 != null) {
                        chat = ce7.s1(i4).M0(Long.valueOf(x24Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    j6bVar2.a(i2, sc6.a0("CurrentGroupStickers", null, 2131751651, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        j6bVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !x24Var.S2) {
                            j6bVar2.setEdit(new View.OnClickListener(this) {
                                public final p24 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    p24 p24Var = this.b;
                                    switch (b) {
                                        case 0:
                                            p24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            p24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        j6bVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final p24 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                p24 p24Var = this.b;
                                switch (b) {
                                    case 0:
                                        p24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        p24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == x24Var.k1) {
                    j6bVar2.b(sc6.M0(2131746083, null), 2131232104, sc6.M0(2131752020, null), 0, 0);
                    return;
                } else if (obj == x24Var.l1) {
                    j6bVar2.a(0, sc6.M0(2131750798, null));
                    return;
                } else if (obj == x24Var.m1) {
                    j6bVar2.a(0, sc6.M0(2131746668, null));
                    return;
                } else {
                    return;
                }
            }
            c34 c34Var = (c34) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    c34Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = x24Var.k1;
                    } else {
                        arrayList = x24Var.l1;
                    }
                }
                if (arrayList == null) {
                    c34Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    c34Var.setHeight(gl.M(8.0f));
                    return;
                } else {
                    int height = x24Var.h.getHeight() - (gl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    c34Var.setHeight(i6);
                    return;
                }
            }
            c34Var.setHeight(gl.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        m5b m5bVar = (m5b) view;
        m5bVar.d(document, null, this.n.get(i), null, false, false);
        m5bVar.setRecent(x24Var.k1.contains(document));
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        x24 x24Var = this.w;
        kqb kqbVar = x24Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new o24(context, true, kqbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new c34(context);
                break;
            case 2:
                j6b j6bVar = new j6b(this.c, false, false, x24Var.a2, x24Var.j2);
                j6bVar.setOnIconClickListener(new se3(this, j6bVar, (byte) 10));
                frameLayout = j6bVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                nrb.X(textView, pqb.Of, null);
                ks2.r(14.0f, 1, 2131749142, textView, null);
                linearLayout.addView(textView, que.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
                textView2.setGravity(17);
                me4.w(textView2, pqb.Ji, null, 1, 14.0f);
                textView2.setBackground(gqb.f(pqb.Fi, 4.0f));
                textView2.setText(sc6.M0(2131752073, null).toUpperCase());
                linearLayout.addView(textView2, que.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final p24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        p24 p24Var = this.b;
                        switch (b) {
                            case 0:
                                x24 x24Var2 = p24Var.w;
                                y14 y14Var = x24Var2.u1;
                                if (y14Var != null) {
                                    y14Var.y(x24Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                x24 x24Var3 = p24Var.w;
                                int i2 = x24Var3.d1;
                                ArrayList arrayList = ot6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ce7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p24 p24Var2 = x24Var3.z0;
                                    if (p24Var2 != null) {
                                        p24Var2.q(1, 2);
                                    }
                                    x24Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new z99(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new z99(-1, x24Var.c1));
                frameLayout = view;
                break;
            case 5:
                j6b j6bVar2 = new j6b(this.c, false, false, x24Var.a2, x24Var.j2);
                j6bVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final p24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        p24 p24Var = this.b;
                        switch (b) {
                            case 0:
                                x24 x24Var2 = p24Var.w;
                                y14 y14Var = x24Var2.u1;
                                if (y14Var != null) {
                                    y14Var.y(x24Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                x24 x24Var3 = p24Var.w;
                                int i2 = x24Var3.d1;
                                ArrayList arrayList = ot6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ce7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p24 p24Var2 = x24Var3.z0;
                                    if (p24Var2 != null) {
                                        p24Var2.q(1, 2);
                                    }
                                    x24Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = j6bVar2;
                break;
            case 6:
                v24 v24Var = new v24(x24Var, false);
                x24Var.G0 = v24Var;
                fu fuVar = new fu(x24Var, context, v24Var);
                fuVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                fuVar.setClipToPadding(false);
                fuVar.i(new dr1((byte) 3));
                fuVar.setOnItemClickListener(new u(this, (byte) 25));
                fuVar.setLayoutParams(new z99(-1, gl.M(52.0f)));
                frameLayout = fuVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = gl.M(13.0f);
                int i2 = pqb.Ef;
                ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.12f, x24Var.y(i2)));
                jrb K = nrb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                nrb.j(linearLayout2, b0, K, null, kqbVar);
                g1f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final p24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        p24 p24Var = this.b;
                        switch (b) {
                            case 0:
                                x24 x24Var2 = p24Var.w;
                                y14 y14Var = x24Var2.u1;
                                if (y14Var != null) {
                                    y14Var.y(x24Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                x24 x24Var3 = p24Var.w;
                                int i22 = x24Var3.d1;
                                ArrayList arrayList = ot6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ce7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p24 p24Var2 = x24Var3.z0;
                                    if (p24Var2 != null) {
                                        p24Var2.q(1, 2);
                                    }
                                    x24Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231899);
                nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, que.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                me4.w(textView3, i2, kqbVar, 1, 11.0f);
                textView3.setText(sc6.M0(2131751710, null));
                linearLayout2.addView(textView3, que.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, que.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new na9(frameLayout);
    }
}
