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
public final class m54 extends bh9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final u54 w;

    public m54(u54 u54Var, Context context) {
        this.w = u54Var;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return ci9Var.a instanceof ch9;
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
        u54 u54Var = this.w;
        ArrayList arrayList = u54Var.h1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = u54Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = nm.q.x;
                }
                this.d = measuredWidth / nm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = u54Var.I1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return u54Var.M1;
                    }
                    if ("recent".equals(obj2)) {
                        return u54Var.J1;
                    }
                    return u54Var.K1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = u54Var.I1;
            }
            return indexOf + i2;
        }
        int i4 = u54Var.K1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = u54Var.J1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m54.G():void");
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
    public final void t(ci9 ci9Var, int i) {
        int i2;
        bxb bxbVar;
        String str;
        int i3;
        u54 u54Var = this.w;
        int i4 = u54Var.g1;
        int i5 = ci9Var.f;
        View view = ci9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            odb odbVar = (odb) view;
                            if (zz6.e0(i4).v0) {
                                i3 = 2131750755;
                            } else {
                                i3 = 2131750756;
                            }
                            odbVar.b(fj6.M0(i3, null), 2131232111, fj6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    ldb ldbVar = (ldb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    ldbVar.setIsLast(z);
                    return;
                }
                odb odbVar2 = (odb) view;
                odbVar2.setHeaderOnClick(null);
                if (i == u54Var.j1) {
                    if (u54Var.k1 && u54Var.l1 == null) {
                        i2 = 0;
                    } else if (u54Var.l1 != null) {
                        i2 = 2131232252;
                    } else {
                        i2 = 2131232111;
                    }
                    if (u54Var.N1 != null) {
                        bxbVar = mk7.w1(i4).O0(Long.valueOf(u54Var.N1.id));
                    } else {
                        bxbVar = null;
                    }
                    if (bxbVar != null) {
                        str = bxbVar.title;
                    } else {
                        str = "Group Stickers";
                    }
                    odbVar2.a(i2, fj6.a0("CurrentGroupStickers", null, 2131751617, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        odbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !u54Var.U2) {
                            odbVar2.setEdit(new View.OnClickListener(this) {
                                public final m54 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    m54 m54Var = this.b;
                                    switch (b) {
                                        case 0:
                                            m54Var.w.x1.l(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            m54Var.w.x1.l(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        odbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final m54 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                m54 m54Var = this.b;
                                switch (b) {
                                    case 0:
                                        m54Var.w.x1.l(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        m54Var.w.x1.l(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == u54Var.n1) {
                    odbVar2.b(fj6.M0(2131745895, null), 2131232111, fj6.M0(2131751986, null), 0, 0);
                    return;
                } else if (obj == u54Var.o1) {
                    odbVar2.a(0, fj6.M0(2131750764, null));
                    return;
                } else if (obj == u54Var.p1) {
                    odbVar2.a(0, fj6.M0(2131746480, null));
                    return;
                } else {
                    return;
                }
            }
            z54 z54Var = (z54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    z54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = u54Var.n1;
                    } else {
                        arrayList = u54Var.o1;
                    }
                }
                if (arrayList == null) {
                    z54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    z54Var.setHeight(nm.M(8.0f));
                    return;
                } else {
                    int height = u54Var.h.getHeight() - (nm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    z54Var.setHeight(i6);
                    return;
                }
            }
            z54Var.setHeight(nm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        qcb qcbVar = (qcb) view;
        qcbVar.d(document, null, this.n.get(i), null, false, false);
        qcbVar.setRecent(u54Var.n1.contains(document));
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        u54 u54Var = this.w;
        ule uleVar = u54Var.d2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new l54(context, true, uleVar, (byte) 0);
                break;
            case 1:
                frameLayout = new z54(context);
                break;
            case 2:
                odb odbVar = new odb(this.c, false, false, u54Var.d2, u54Var.l2);
                odbVar.setOnIconClickListener(new vh3(this, odbVar, (byte) 10));
                frameLayout = odbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                ane.X(textView, yle.If, null);
                eu2.q(14.0f, 1, 2131749038, textView, null);
                linearLayout.addView(textView, euh.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(nm.M(17.0f), 0, nm.M(17.0f), 0);
                textView2.setGravity(17);
                sh4.w(textView2, yle.Bi, null, 1, 14.0f);
                textView2.setBackground(qle.f(yle.xi, 4.0f));
                textView2.setText(fj6.M0(2131752039, null).toUpperCase());
                linearLayout.addView(textView2, euh.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final m54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        m54 m54Var = this.b;
                        switch (b) {
                            case 0:
                                u54 u54Var2 = m54Var.w;
                                w44 w44Var = u54Var2.x1;
                                if (w44Var != null) {
                                    w44Var.x(u54Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                u54 u54Var3 = m54Var.w;
                                int i2 = u54Var3.g1;
                                ArrayList arrayList = zz6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    mk7.w1(i2).e4.edit().putLong("featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                                    m54 m54Var2 = u54Var3.C0;
                                    if (m54Var2 != null) {
                                        m54Var2.q(1, 2);
                                    }
                                    u54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = m54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new oh9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new oh9(-1, u54Var.f1));
                frameLayout = view;
                break;
            case 5:
                odb odbVar2 = new odb(this.c, false, false, u54Var.d2, u54Var.l2);
                odbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final m54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        m54 m54Var = this.b;
                        switch (b) {
                            case 0:
                                u54 u54Var2 = m54Var.w;
                                w44 w44Var = u54Var2.x1;
                                if (w44Var != null) {
                                    w44Var.x(u54Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                u54 u54Var3 = m54Var.w;
                                int i2 = u54Var3.g1;
                                ArrayList arrayList = zz6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    mk7.w1(i2).e4.edit().putLong("featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                                    m54 m54Var2 = u54Var3.C0;
                                    if (m54Var2 != null) {
                                        m54Var2.q(1, 2);
                                    }
                                    u54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = m54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = odbVar2;
                break;
            case 6:
                s54 s54Var = new s54(u54Var, false);
                u54Var.J0 = s54Var;
                ov ovVar = new ov(u54Var, context, s54Var);
                ovVar.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
                ovVar.setClipToPadding(false);
                ovVar.i(new uj3((byte) 2));
                ovVar.setOnItemClickListener(new t(this, (byte) 26));
                ovVar.setLayoutParams(new oh9(-1, nm.M(52.0f)));
                frameLayout = ovVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = nm.M(13.0f);
                int i2 = yle.yf;
                ShapeDrawable Z = yle.Z(M, yle.q1(0.12f, u54Var.x(i2)));
                wme K = ane.K(0.12f, i2);
                linearLayout2.setBackground(Z);
                ane.j(linearLayout2, Z, K, null, uleVar);
                u0i.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final m54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        m54 m54Var = this.b;
                        switch (b) {
                            case 0:
                                u54 u54Var2 = m54Var.w;
                                w44 w44Var = u54Var2.x1;
                                if (w44Var != null) {
                                    w44Var.x(u54Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                u54 u54Var3 = m54Var.w;
                                int i22 = u54Var3.g1;
                                ArrayList arrayList = zz6.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    mk7.w1(i22).e4.edit().putLong("featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                                    m54 m54Var2 = u54Var3.C0;
                                    if (m54Var2 != null) {
                                        m54Var2.q(1, 2);
                                    }
                                    u54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = m54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231905);
                ane.s(imageView, i2, uleVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, euh.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                sh4.w(textView3, i2, uleVar, 1, 11.0f);
                textView3.setText(fj6.M0(2131751676, null));
                linearLayout2.addView(textView3, euh.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, euh.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new ci9(frameLayout);
    }
}
