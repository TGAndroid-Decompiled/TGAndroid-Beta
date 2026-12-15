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
public final class g54 extends cg9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final o54 w;

    public g54(o54 o54Var, Context context) {
        this.w = o54Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return eh9Var.a instanceof dg9;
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
        o54 o54Var = this.w;
        ArrayList arrayList = o54Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = o54Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = bm.q.x;
                }
                this.d = measuredWidth / bm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = o54Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return o54Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return o54Var.G1;
                    }
                    return o54Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = o54Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = o54Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = o54Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g54.G():void");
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        o54 o54Var = this.w;
        int i4 = o54Var.d1;
        int i5 = eh9Var.f;
        View view = eh9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            rdb rdbVar = (rdb) view;
                            if (py6.d0(i4).s0) {
                                i3 = 2131750791;
                            } else {
                                i3 = 2131750792;
                            }
                            rdbVar.b(hi6.M0(i3, null), 2131232106, hi6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    odb odbVar = (odb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    odbVar.setIsLast(z);
                    return;
                }
                rdb rdbVar2 = (rdb) view;
                rdbVar2.setHeaderOnClick(null);
                if (i == o54Var.g1) {
                    if (o54Var.h1 && o54Var.i1 == null) {
                        i2 = 0;
                    } else if (o54Var.i1 != null) {
                        i2 = 2131232247;
                    } else {
                        i2 = 2131232106;
                    }
                    if (o54Var.K1 != null) {
                        chat = lj7.s1(i4).M0(Long.valueOf(o54Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    rdbVar2.a(i2, hi6.a0("CurrentGroupStickers", null, 2131751653, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        rdbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !o54Var.S2) {
                            rdbVar2.setEdit(new View.OnClickListener(this) {
                                public final g54 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    g54 g54Var = this.b;
                                    switch (b) {
                                        case 0:
                                            g54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            g54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        rdbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final g54 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                g54 g54Var = this.b;
                                switch (b) {
                                    case 0:
                                        g54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        g54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == o54Var.k1) {
                    rdbVar2.b(hi6.M0(2131746006, null), 2131232106, hi6.M0(2131752022, null), 0, 0);
                    return;
                } else if (obj == o54Var.l1) {
                    rdbVar2.a(0, hi6.M0(2131750800, null));
                    return;
                } else if (obj == o54Var.m1) {
                    rdbVar2.a(0, hi6.M0(2131746591, null));
                    return;
                } else {
                    return;
                }
            }
            t54 t54Var = (t54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    t54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = o54Var.k1;
                    } else {
                        arrayList = o54Var.l1;
                    }
                }
                if (arrayList == null) {
                    t54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    t54Var.setHeight(bm.M(8.0f));
                    return;
                } else {
                    int height = o54Var.h.getHeight() - (bm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    t54Var.setHeight(i6);
                    return;
                }
            }
            t54Var.setHeight(bm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        ucb ucbVar = (ucb) view;
        ucbVar.d(document, null, this.n.get(i), null, false, false);
        ucbVar.setRecent(o54Var.k1.contains(document));
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        o54 o54Var = this.w;
        yxb yxbVar = o54Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new f54(context, true, yxbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new t54(context);
                break;
            case 2:
                rdb rdbVar = new rdb(this.c, false, false, o54Var.a2, o54Var.j2);
                rdbVar.setOnIconClickListener(new eh3(this, rdbVar, (byte) 10));
                frameLayout = rdbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                ezb.X(textView, cyb.If, null);
                zu2.p(14.0f, 1, 2131749117, textView, null);
                linearLayout.addView(textView, h3f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
                textView2.setGravity(17);
                zu2.s(textView2, cyb.Bi, null, 1, 14.0f);
                textView2.setBackground(uxb.f(cyb.xi, 4.0f));
                textView2.setText(hi6.M0(2131752075, null).toUpperCase());
                linearLayout.addView(textView2, h3f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final g54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        g54 g54Var = this.b;
                        switch (b) {
                            case 0:
                                o54 o54Var2 = g54Var.w;
                                p44 p44Var = o54Var2.u1;
                                if (p44Var != null) {
                                    p44Var.y(o54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                o54 o54Var3 = g54Var.w;
                                int i2 = o54Var3.d1;
                                ArrayList arrayList = py6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    lj7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    g54 g54Var2 = o54Var3.z0;
                                    if (g54Var2 != null) {
                                        g54Var2.q(1, 2);
                                    }
                                    o54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = g54Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).ka();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new qg9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new qg9(-1, o54Var.c1));
                frameLayout = view;
                break;
            case 5:
                rdb rdbVar2 = new rdb(this.c, false, false, o54Var.a2, o54Var.j2);
                rdbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final g54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        g54 g54Var = this.b;
                        switch (b) {
                            case 0:
                                o54 o54Var2 = g54Var.w;
                                p44 p44Var = o54Var2.u1;
                                if (p44Var != null) {
                                    p44Var.y(o54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                o54 o54Var3 = g54Var.w;
                                int i2 = o54Var3.d1;
                                ArrayList arrayList = py6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    lj7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    g54 g54Var2 = o54Var3.z0;
                                    if (g54Var2 != null) {
                                        g54Var2.q(1, 2);
                                    }
                                    o54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = g54Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).ka();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = rdbVar2;
                break;
            case 6:
                m54 m54Var = new m54(o54Var, false);
                o54Var.G0 = m54Var;
                cv cvVar = new cv(o54Var, context, m54Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new js1((byte) 3));
                cvVar.setOnItemClickListener(new u(this, (byte) 25));
                cvVar.setLayoutParams(new qg9(-1, bm.M(52.0f)));
                frameLayout = cvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = bm.M(13.0f);
                int i2 = cyb.yf;
                ShapeDrawable Y = cyb.Y(M, cyb.p1(0.12f, o54Var.y(i2)));
                azb K = ezb.K(0.12f, i2);
                linearLayout2.setBackground(Y);
                ezb.j(linearLayout2, Y, K, null, yxbVar);
                r9f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final g54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        g54 g54Var = this.b;
                        switch (b) {
                            case 0:
                                o54 o54Var2 = g54Var.w;
                                p44 p44Var = o54Var2.u1;
                                if (p44Var != null) {
                                    p44Var.y(o54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                o54 o54Var3 = g54Var.w;
                                int i22 = o54Var3.d1;
                                ArrayList arrayList = py6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    lj7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    g54 g54Var2 = o54Var3.z0;
                                    if (g54Var2 != null) {
                                        g54Var2.q(1, 2);
                                    }
                                    o54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = g54Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).ka();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231900);
                ezb.s(imageView, i2, yxbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, h3f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                zu2.s(textView3, i2, yxbVar, 1, 11.0f);
                textView3.setText(hi6.M0(2131751712, null));
                linearLayout2.addView(textView3, h3f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, h3f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new eh9(frameLayout);
    }
}
