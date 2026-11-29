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
public final class l34 extends t99 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final t34 w;

    public l34(t34 t34Var, Context context) {
        this.w = t34Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return xa9Var.a instanceof u99;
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
        t34 t34Var = this.w;
        ArrayList arrayList = t34Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = t34Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = hm.q.x;
                }
                this.d = measuredWidth / hm.L(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = t34Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return t34Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return t34Var.G1;
                    }
                    return t34Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = t34Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = t34Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = t34Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l34.G():void");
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        t34 t34Var = this.w;
        int i4 = t34Var.d1;
        int i5 = xa9Var.f;
        View view = xa9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            q6b q6bVar = (q6b) view;
                            if (iu6.d0(i4).s0) {
                                i3 = 2131750765;
                            } else {
                                i3 = 2131750766;
                            }
                            q6bVar.b(nd6.M0(i3, null), 2131232102, nd6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    n6b n6bVar = (n6b) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    n6bVar.setIsLast(z);
                    return;
                }
                q6b q6bVar2 = (q6b) view;
                q6bVar2.setHeaderOnClick(null);
                if (i == t34Var.g1) {
                    if (t34Var.h1 && t34Var.i1 == null) {
                        i2 = 0;
                    } else if (t34Var.i1 != null) {
                        i2 = 2131232243;
                    } else {
                        i2 = 2131232102;
                    }
                    if (t34Var.K1 != null) {
                        chat = ye7.t1(i4).N0(Long.valueOf(t34Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    q6bVar2.a(i2, nd6.a0("CurrentGroupStickers", null, 2131751627, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        q6bVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !t34Var.S2) {
                            q6bVar2.setEdit(new View.OnClickListener(this) {
                                public final l34 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    l34 l34Var = this.b;
                                    switch (b) {
                                        case 0:
                                            l34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            l34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        q6bVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final l34 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                l34 l34Var = this.b;
                                switch (b) {
                                    case 0:
                                        l34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        l34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == t34Var.k1) {
                    q6bVar2.b(nd6.M0(2131746059, null), 2131232102, nd6.M0(2131751996, null), 0, 0);
                    return;
                } else if (obj == t34Var.l1) {
                    q6bVar2.a(0, nd6.M0(2131750774, null));
                    return;
                } else if (obj == t34Var.m1) {
                    q6bVar2.a(0, nd6.M0(2131746644, null));
                    return;
                } else {
                    return;
                }
            }
            y34 y34Var = (y34) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    y34Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = t34Var.k1;
                    } else {
                        arrayList = t34Var.l1;
                    }
                }
                if (arrayList == null) {
                    y34Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    y34Var.setHeight(hm.L(8.0f));
                    return;
                } else {
                    int height = t34Var.h.getHeight() - (hm.L(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    y34Var.setHeight(i6);
                    return;
                }
            }
            y34Var.setHeight(hm.L(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        t5b t5bVar = (t5b) view;
        t5bVar.d(document, null, this.n.get(i), null, false, false);
        t5bVar.setRecent(t34Var.k1.contains(document));
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        t34 t34Var = this.w;
        wqb wqbVar = t34Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new k34(context, true, wqbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new y34(context);
                break;
            case 2:
                q6b q6bVar = new q6b(this.c, false, false, t34Var.a2, t34Var.j2);
                q6bVar.setOnIconClickListener(new sf3(this, q6bVar, (byte) 10));
                frameLayout = q6bVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                asb.X(textView, brb.Of, null);
                ht2.r(14.0f, 1, 2131749118, textView, null);
                linearLayout.addView(textView, dve.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(hm.L(17.0f), 0, hm.L(17.0f), 0);
                textView2.setGravity(17);
                te4.w(textView2, brb.Ji, null, 1, 14.0f);
                textView2.setBackground(sqb.f(brb.Fi, 4.0f));
                textView2.setText(nd6.M0(2131752049, null).toUpperCase());
                linearLayout.addView(textView2, dve.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final l34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        l34 l34Var = this.b;
                        switch (b) {
                            case 0:
                                t34 t34Var2 = l34Var.w;
                                u24 u24Var = t34Var2.u1;
                                if (u24Var != null) {
                                    u24Var.y(t34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                t34 t34Var3 = l34Var.w;
                                int i2 = t34Var3.d1;
                                ArrayList arrayList = iu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ye7.t1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    l34 l34Var2 = t34Var3.z0;
                                    if (l34Var2 != null) {
                                        l34Var2.q(1, 2);
                                    }
                                    t34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = l34Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).oa();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new ja9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new ja9(-1, t34Var.c1));
                frameLayout = view;
                break;
            case 5:
                q6b q6bVar2 = new q6b(this.c, false, false, t34Var.a2, t34Var.j2);
                q6bVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final l34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        l34 l34Var = this.b;
                        switch (b) {
                            case 0:
                                t34 t34Var2 = l34Var.w;
                                u24 u24Var = t34Var2.u1;
                                if (u24Var != null) {
                                    u24Var.y(t34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                t34 t34Var3 = l34Var.w;
                                int i2 = t34Var3.d1;
                                ArrayList arrayList = iu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ye7.t1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    l34 l34Var2 = t34Var3.z0;
                                    if (l34Var2 != null) {
                                        l34Var2.q(1, 2);
                                    }
                                    t34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = l34Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).oa();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = q6bVar2;
                break;
            case 6:
                r34 r34Var = new r34(t34Var, false);
                t34Var.G0 = r34Var;
                fv fvVar = new fv(t34Var, context, r34Var);
                fvVar.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
                fvVar.setClipToPadding(false);
                fvVar.i(new bs1((byte) 3));
                fvVar.setOnItemClickListener(new u(this, (byte) 26));
                fvVar.setLayoutParams(new ja9(-1, hm.L(52.0f)));
                frameLayout = fvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int L = hm.L(13.0f);
                int i2 = brb.Ef;
                ShapeDrawable b0 = brb.b0(L, brb.p1(0.12f, t34Var.x(i2)));
                wrb K = asb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                asb.j(linearLayout2, b0, K, null, wqbVar);
                s1f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final l34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        l34 l34Var = this.b;
                        switch (b) {
                            case 0:
                                t34 t34Var2 = l34Var.w;
                                u24 u24Var = t34Var2.u1;
                                if (u24Var != null) {
                                    u24Var.y(t34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                t34 t34Var3 = l34Var.w;
                                int i22 = t34Var3.d1;
                                ArrayList arrayList = iu6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ye7.t1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    l34 l34Var2 = t34Var3.z0;
                                    if (l34Var2 != null) {
                                        l34Var2.q(1, 2);
                                    }
                                    t34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = l34Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).oa();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231897);
                asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, dve.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                te4.w(textView3, i2, wqbVar, 1, 11.0f);
                textView3.setText(nd6.M0(2131751686, null));
                linearLayout2.addView(textView3, dve.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, dve.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new xa9(frameLayout);
    }
}
