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
public final class o34 extends pb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final w34 w;

    public o34(w34 w34Var, Context context) {
        this.w = w34Var;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return vc9Var.a instanceof qb9;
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
        w34 w34Var = this.w;
        ArrayList arrayList = w34Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = w34Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = gl.q.x;
                }
                this.d = measuredWidth / gl.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = w34Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return w34Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return w34Var.G1;
                    }
                    return w34Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = w34Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = w34Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = w34Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o34.G():void");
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
    public final void t(vc9 vc9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        w34 w34Var = this.w;
        int i4 = w34Var.d1;
        int i5 = vc9Var.f;
        View view = vc9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            r8b r8bVar = (r8b) view;
                            if (nv6.d0(i4).s0) {
                                i3 = 2131750789;
                            } else {
                                i3 = 2131750790;
                            }
                            r8bVar.b(ue6.M0(i3, null), 2131232104, ue6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    o8b o8bVar = (o8b) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    o8bVar.setIsLast(z);
                    return;
                }
                r8b r8bVar2 = (r8b) view;
                r8bVar2.setHeaderOnClick(null);
                if (i == w34Var.g1) {
                    if (w34Var.h1 && w34Var.i1 == null) {
                        i2 = 0;
                    } else if (w34Var.i1 != null) {
                        i2 = 2131232245;
                    } else {
                        i2 = 2131232104;
                    }
                    if (w34Var.K1 != null) {
                        chat = fg7.s1(i4).M0(Long.valueOf(w34Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    r8bVar2.a(i2, ue6.a0("CurrentGroupStickers", null, 2131751651, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        r8bVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !w34Var.S2) {
                            r8bVar2.setEdit(new View.OnClickListener(this) {
                                public final o34 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    o34 o34Var = this.b;
                                    switch (b) {
                                        case 0:
                                            o34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            o34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        r8bVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final o34 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                o34 o34Var = this.b;
                                switch (b) {
                                    case 0:
                                        o34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        o34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == w34Var.k1) {
                    r8bVar2.b(ue6.M0(2131746083, null), 2131232104, ue6.M0(2131752020, null), 0, 0);
                    return;
                } else if (obj == w34Var.l1) {
                    r8bVar2.a(0, ue6.M0(2131750798, null));
                    return;
                } else if (obj == w34Var.m1) {
                    r8bVar2.a(0, ue6.M0(2131746668, null));
                    return;
                } else {
                    return;
                }
            }
            b44 b44Var = (b44) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    b44Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = w34Var.k1;
                    } else {
                        arrayList = w34Var.l1;
                    }
                }
                if (arrayList == null) {
                    b44Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    b44Var.setHeight(gl.M(8.0f));
                    return;
                } else {
                    int height = w34Var.h.getHeight() - (gl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    b44Var.setHeight(i6);
                    return;
                }
            }
            b44Var.setHeight(gl.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        u7b u7bVar = (u7b) view;
        u7bVar.d(document, null, this.n.get(i), null, false, false);
        u7bVar.setRecent(w34Var.k1.contains(document));
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        w34 w34Var = this.w;
        vsb vsbVar = w34Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new n34(context, true, vsbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new b44(context);
                break;
            case 2:
                r8b r8bVar = new r8b(this.c, false, false, w34Var.a2, w34Var.j2);
                r8bVar.setOnIconClickListener(new pf3(this, r8bVar, (byte) 10));
                frameLayout = r8bVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                xtb.X(textView, zsb.Of, null);
                et2.q(14.0f, 1, 2131749142, textView, null);
                linearLayout.addView(textView, rxe.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
                textView2.setGravity(17);
                nf4.x(textView2, zsb.Ji, null, 1, 14.0f);
                textView2.setBackground(rsb.f(zsb.Fi, 4.0f));
                textView2.setText(ue6.M0(2131752073, null).toUpperCase());
                linearLayout.addView(textView2, rxe.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final o34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        o34 o34Var = this.b;
                        switch (b) {
                            case 0:
                                w34 w34Var2 = o34Var.w;
                                x24 x24Var = w34Var2.u1;
                                if (x24Var != null) {
                                    x24Var.y(w34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w34 w34Var3 = o34Var.w;
                                int i2 = w34Var3.d1;
                                ArrayList arrayList = nv6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o34 o34Var2 = w34Var3.z0;
                                    if (o34Var2 != null) {
                                        o34Var2.q(1, 2);
                                    }
                                    w34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = o34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new hc9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new hc9(-1, w34Var.c1));
                frameLayout = view;
                break;
            case 5:
                r8b r8bVar2 = new r8b(this.c, false, false, w34Var.a2, w34Var.j2);
                r8bVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final o34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        o34 o34Var = this.b;
                        switch (b) {
                            case 0:
                                w34 w34Var2 = o34Var.w;
                                x24 x24Var = w34Var2.u1;
                                if (x24Var != null) {
                                    x24Var.y(w34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w34 w34Var3 = o34Var.w;
                                int i2 = w34Var3.d1;
                                ArrayList arrayList = nv6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o34 o34Var2 = w34Var3.z0;
                                    if (o34Var2 != null) {
                                        o34Var2.q(1, 2);
                                    }
                                    w34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = o34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = r8bVar2;
                break;
            case 6:
                u34 u34Var = new u34(w34Var, false);
                w34Var.G0 = u34Var;
                eu euVar = new eu(w34Var, context, u34Var);
                euVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                euVar.setClipToPadding(false);
                euVar.i(new or1((byte) 3));
                euVar.setOnItemClickListener(new u(this, (byte) 25));
                euVar.setLayoutParams(new hc9(-1, gl.M(52.0f)));
                frameLayout = euVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = gl.M(13.0f);
                int i2 = zsb.Ef;
                ShapeDrawable b0 = zsb.b0(M, zsb.p1(0.12f, w34Var.y(i2)));
                ttb K = xtb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                xtb.j(linearLayout2, b0, K, null, vsbVar);
                c4f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final o34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        o34 o34Var = this.b;
                        switch (b) {
                            case 0:
                                w34 w34Var2 = o34Var.w;
                                x24 x24Var = w34Var2.u1;
                                if (x24Var != null) {
                                    x24Var.y(w34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w34 w34Var3 = o34Var.w;
                                int i22 = w34Var3.d1;
                                ArrayList arrayList = nv6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o34 o34Var2 = w34Var3.z0;
                                    if (o34Var2 != null) {
                                        o34Var2.q(1, 2);
                                    }
                                    w34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = o34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231899);
                xtb.s(imageView, i2, vsbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, rxe.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                nf4.x(textView3, i2, vsbVar, 1, 11.0f);
                textView3.setText(ue6.M0(2131751710, null));
                linearLayout2.addView(textView3, rxe.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, rxe.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new vc9(frameLayout);
    }
}
