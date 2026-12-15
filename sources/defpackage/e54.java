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
public final class e54 extends zf9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final m54 w;

    public e54(m54 m54Var, Context context) {
        this.w = m54Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return bh9Var.a instanceof ag9;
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
        m54 m54Var = this.w;
        ArrayList arrayList = m54Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = m54Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = bm.q.x;
                }
                this.d = measuredWidth / bm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = m54Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return m54Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return m54Var.G1;
                    }
                    return m54Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = m54Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = m54Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = m54Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e54.G():void");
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
    public final void t(bh9 bh9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        m54 m54Var = this.w;
        int i4 = m54Var.d1;
        int i5 = bh9Var.f;
        View view = bh9Var.a;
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
                            if (my6.d0(i4).s0) {
                                i3 = 2131750791;
                            } else {
                                i3 = 2131750792;
                            }
                            odbVar.b(fi6.M0(i3, null), 2131232106, fi6.M0(2131754894, null), 0, 0);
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
                if (i == m54Var.g1) {
                    if (m54Var.h1 && m54Var.i1 == null) {
                        i2 = 0;
                    } else if (m54Var.i1 != null) {
                        i2 = 2131232247;
                    } else {
                        i2 = 2131232106;
                    }
                    if (m54Var.K1 != null) {
                        chat = ij7.s1(i4).M0(Long.valueOf(m54Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    odbVar2.a(i2, fi6.a0("CurrentGroupStickers", null, 2131751653, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        odbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !m54Var.S2) {
                            odbVar2.setEdit(new View.OnClickListener(this) {
                                public final e54 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    e54 e54Var = this.b;
                                    switch (b) {
                                        case 0:
                                            e54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            e54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        odbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final e54 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                e54 e54Var = this.b;
                                switch (b) {
                                    case 0:
                                        e54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        e54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == m54Var.k1) {
                    odbVar2.b(fi6.M0(2131746006, null), 2131232106, fi6.M0(2131752022, null), 0, 0);
                    return;
                } else if (obj == m54Var.l1) {
                    odbVar2.a(0, fi6.M0(2131750800, null));
                    return;
                } else if (obj == m54Var.m1) {
                    odbVar2.a(0, fi6.M0(2131746591, null));
                    return;
                } else {
                    return;
                }
            }
            r54 r54Var = (r54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    r54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = m54Var.k1;
                    } else {
                        arrayList = m54Var.l1;
                    }
                }
                if (arrayList == null) {
                    r54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    r54Var.setHeight(bm.M(8.0f));
                    return;
                } else {
                    int height = m54Var.h.getHeight() - (bm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    r54Var.setHeight(i6);
                    return;
                }
            }
            r54Var.setHeight(bm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        rcb rcbVar = (rcb) view;
        rcbVar.d(document, null, this.n.get(i), null, false, false);
        rcbVar.setRecent(m54Var.k1.contains(document));
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        m54 m54Var = this.w;
        rxb rxbVar = m54Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new d54(context, true, rxbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new r54(context);
                break;
            case 2:
                odb odbVar = new odb(this.c, false, false, m54Var.a2, m54Var.j2);
                odbVar.setOnIconClickListener(new eh3(this, odbVar, (byte) 10));
                frameLayout = odbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                xyb.X(textView, vxb.If, null);
                zu2.p(14.0f, 1, 2131749117, textView, null);
                linearLayout.addView(textView, x2f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
                textView2.setGravity(17);
                zu2.s(textView2, vxb.Bi, null, 1, 14.0f);
                textView2.setBackground(nxb.f(vxb.xi, 4.0f));
                textView2.setText(fi6.M0(2131752075, null).toUpperCase());
                linearLayout.addView(textView2, x2f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final e54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        e54 e54Var = this.b;
                        switch (b) {
                            case 0:
                                m54 m54Var2 = e54Var.w;
                                n44 n44Var = m54Var2.u1;
                                if (n44Var != null) {
                                    n44Var.y(m54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                m54 m54Var3 = e54Var.w;
                                int i2 = m54Var3.d1;
                                ArrayList arrayList = my6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ij7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    e54 e54Var2 = m54Var3.z0;
                                    if (e54Var2 != null) {
                                        e54Var2.q(1, 2);
                                    }
                                    m54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = e54Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).ka();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new ng9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new ng9(-1, m54Var.c1));
                frameLayout = view;
                break;
            case 5:
                odb odbVar2 = new odb(this.c, false, false, m54Var.a2, m54Var.j2);
                odbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final e54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        e54 e54Var = this.b;
                        switch (b) {
                            case 0:
                                m54 m54Var2 = e54Var.w;
                                n44 n44Var = m54Var2.u1;
                                if (n44Var != null) {
                                    n44Var.y(m54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                m54 m54Var3 = e54Var.w;
                                int i2 = m54Var3.d1;
                                ArrayList arrayList = my6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ij7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    e54 e54Var2 = m54Var3.z0;
                                    if (e54Var2 != null) {
                                        e54Var2.q(1, 2);
                                    }
                                    m54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = e54Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).ka();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = odbVar2;
                break;
            case 6:
                k54 k54Var = new k54(m54Var, false);
                m54Var.G0 = k54Var;
                cv cvVar = new cv(m54Var, context, k54Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new js1((byte) 3));
                cvVar.setOnItemClickListener(new u(this, (byte) 25));
                cvVar.setLayoutParams(new ng9(-1, bm.M(52.0f)));
                frameLayout = cvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = bm.M(13.0f);
                int i2 = vxb.yf;
                ShapeDrawable Y = vxb.Y(M, vxb.p1(0.12f, m54Var.y(i2)));
                tyb K = xyb.K(0.12f, i2);
                linearLayout2.setBackground(Y);
                xyb.j(linearLayout2, Y, K, null, rxbVar);
                h9f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final e54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        e54 e54Var = this.b;
                        switch (b) {
                            case 0:
                                m54 m54Var2 = e54Var.w;
                                n44 n44Var = m54Var2.u1;
                                if (n44Var != null) {
                                    n44Var.y(m54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                m54 m54Var3 = e54Var.w;
                                int i22 = m54Var3.d1;
                                ArrayList arrayList = my6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ij7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    e54 e54Var2 = m54Var3.z0;
                                    if (e54Var2 != null) {
                                        e54Var2.q(1, 2);
                                    }
                                    m54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = e54Var.w.Z1;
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
                xyb.s(imageView, i2, rxbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, x2f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                zu2.s(textView3, i2, rxbVar, 1, 11.0f);
                textView3.setText(fi6.M0(2131751712, null));
                linearLayout2.addView(textView3, x2f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, x2f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new bh9(frameLayout);
    }
}
