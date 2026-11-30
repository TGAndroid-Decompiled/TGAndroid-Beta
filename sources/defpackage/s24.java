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
public final class s24 extends qa9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final a34 w;

    public s24(a34 a34Var, Context context) {
        this.w = a34Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return ub9Var.a instanceof ra9;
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
        a34 a34Var = this.w;
        ArrayList arrayList = a34Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = a34Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = hl.q.x;
                }
                this.d = measuredWidth / hl.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = a34Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return a34Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return a34Var.G1;
                    }
                    return a34Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = a34Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = a34Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = a34Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s24.G():void");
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
    public final void t(ub9 ub9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        a34 a34Var = this.w;
        int i4 = a34Var.d1;
        int i5 = ub9Var.f;
        View view = ub9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            p7b p7bVar = (p7b) view;
                            if (qu6.d0(i4).s0) {
                                i3 = 2131750789;
                            } else {
                                i3 = 2131750790;
                            }
                            p7bVar.b(xd6.M0(i3, null), 2131232104, xd6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    m7b m7bVar = (m7b) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    m7bVar.setIsLast(z);
                    return;
                }
                p7b p7bVar2 = (p7b) view;
                p7bVar2.setHeaderOnClick(null);
                if (i == a34Var.g1) {
                    if (a34Var.h1 && a34Var.i1 == null) {
                        i2 = 0;
                    } else if (a34Var.i1 != null) {
                        i2 = 2131232245;
                    } else {
                        i2 = 2131232104;
                    }
                    if (a34Var.K1 != null) {
                        chat = ef7.s1(i4).M0(Long.valueOf(a34Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    p7bVar2.a(i2, xd6.a0("CurrentGroupStickers", null, 2131751651, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        p7bVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !a34Var.S2) {
                            p7bVar2.setEdit(new View.OnClickListener(this) {
                                public final s24 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    s24 s24Var = this.b;
                                    switch (b) {
                                        case 0:
                                            s24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            s24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        p7bVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final s24 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                s24 s24Var = this.b;
                                switch (b) {
                                    case 0:
                                        s24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        s24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == a34Var.k1) {
                    p7bVar2.b(xd6.M0(2131746083, null), 2131232104, xd6.M0(2131752020, null), 0, 0);
                    return;
                } else if (obj == a34Var.l1) {
                    p7bVar2.a(0, xd6.M0(2131750798, null));
                    return;
                } else if (obj == a34Var.m1) {
                    p7bVar2.a(0, xd6.M0(2131746668, null));
                    return;
                } else {
                    return;
                }
            }
            f34 f34Var = (f34) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    f34Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = a34Var.k1;
                    } else {
                        arrayList = a34Var.l1;
                    }
                }
                if (arrayList == null) {
                    f34Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    f34Var.setHeight(hl.M(8.0f));
                    return;
                } else {
                    int height = a34Var.h.getHeight() - (hl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    f34Var.setHeight(i6);
                    return;
                }
            }
            f34Var.setHeight(hl.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        s6b s6bVar = (s6b) view;
        s6bVar.d(document, null, this.n.get(i), null, false, false);
        s6bVar.setRecent(a34Var.k1.contains(document));
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        a34 a34Var = this.w;
        trb trbVar = a34Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new r24(context, true, trbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new f34(context);
                break;
            case 2:
                p7b p7bVar = new p7b(this.c, false, false, a34Var.a2, a34Var.j2);
                p7bVar.setOnIconClickListener(new ve3(this, p7bVar, (byte) 10));
                frameLayout = p7bVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                vsb.X(textView, xrb.Of, null);
                ls2.q(14.0f, 1, 2131749142, textView, null);
                linearLayout.addView(textView, rwe.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(hl.M(17.0f), 0, hl.M(17.0f), 0);
                textView2.setGravity(17);
                se4.x(textView2, xrb.Ji, null, 1, 14.0f);
                textView2.setBackground(prb.f(xrb.Fi, 4.0f));
                textView2.setText(xd6.M0(2131752073, null).toUpperCase());
                linearLayout.addView(textView2, rwe.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final s24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        s24 s24Var = this.b;
                        switch (b) {
                            case 0:
                                a34 a34Var2 = s24Var.w;
                                b24 b24Var = a34Var2.u1;
                                if (b24Var != null) {
                                    b24Var.y(a34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                a34 a34Var3 = s24Var.w;
                                int i2 = a34Var3.d1;
                                ArrayList arrayList = qu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ef7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s24 s24Var2 = a34Var3.z0;
                                    if (s24Var2 != null) {
                                        s24Var2.q(1, 2);
                                    }
                                    a34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = s24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new gb9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new gb9(-1, a34Var.c1));
                frameLayout = view;
                break;
            case 5:
                p7b p7bVar2 = new p7b(this.c, false, false, a34Var.a2, a34Var.j2);
                p7bVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final s24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        s24 s24Var = this.b;
                        switch (b) {
                            case 0:
                                a34 a34Var2 = s24Var.w;
                                b24 b24Var = a34Var2.u1;
                                if (b24Var != null) {
                                    b24Var.y(a34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                a34 a34Var3 = s24Var.w;
                                int i2 = a34Var3.d1;
                                ArrayList arrayList = qu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ef7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s24 s24Var2 = a34Var3.z0;
                                    if (s24Var2 != null) {
                                        s24Var2.q(1, 2);
                                    }
                                    a34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = s24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = p7bVar2;
                break;
            case 6:
                y24 y24Var = new y24(a34Var, false);
                a34Var.G0 = y24Var;
                fu fuVar = new fu(a34Var, context, y24Var);
                fuVar.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), 0);
                fuVar.setClipToPadding(false);
                fuVar.i(new dr1((byte) 3));
                fuVar.setOnItemClickListener(new u(this, (byte) 25));
                fuVar.setLayoutParams(new gb9(-1, hl.M(52.0f)));
                frameLayout = fuVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = hl.M(13.0f);
                int i2 = xrb.Ef;
                ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.12f, a34Var.x(i2)));
                rsb K = vsb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                vsb.j(linearLayout2, b0, K, null, trbVar);
                c3f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final s24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        s24 s24Var = this.b;
                        switch (b) {
                            case 0:
                                a34 a34Var2 = s24Var.w;
                                b24 b24Var = a34Var2.u1;
                                if (b24Var != null) {
                                    b24Var.y(a34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                a34 a34Var3 = s24Var.w;
                                int i22 = a34Var3.d1;
                                ArrayList arrayList = qu6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ef7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s24 s24Var2 = a34Var3.z0;
                                    if (s24Var2 != null) {
                                        s24Var2.q(1, 2);
                                    }
                                    a34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = s24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231899);
                vsb.s(imageView, i2, trbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, rwe.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                se4.x(textView3, i2, trbVar, 1, 11.0f);
                textView3.setText(xd6.M0(2131751710, null));
                linearLayout2.addView(textView3, rwe.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, rwe.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new ub9(frameLayout);
    }
}
