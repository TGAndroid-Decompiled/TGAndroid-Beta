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
public final class q44 extends xe9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final y44 w;

    public q44(y44 y44Var, Context context) {
        this.w = y44Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return zf9Var.a instanceof ye9;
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
        y44 y44Var = this.w;
        ArrayList arrayList = y44Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = y44Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = am.q.x;
                }
                this.d = measuredWidth / am.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = y44Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return y44Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return y44Var.G1;
                    }
                    return y44Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = y44Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = y44Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = y44Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q44.G():void");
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        y44 y44Var = this.w;
        int i4 = y44Var.d1;
        int i5 = zf9Var.f;
        View view = zf9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            bcb bcbVar = (bcb) view;
                            if (rx6.d0(i4).s0) {
                                i3 = 2131750791;
                            } else {
                                i3 = 2131750792;
                            }
                            bcbVar.b(jh6.M0(i3, null), 2131232106, jh6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    ybb ybbVar = (ybb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    ybbVar.setIsLast(z);
                    return;
                }
                bcb bcbVar2 = (bcb) view;
                bcbVar2.setHeaderOnClick(null);
                if (i == y44Var.g1) {
                    if (y44Var.h1 && y44Var.i1 == null) {
                        i2 = 0;
                    } else if (y44Var.i1 != null) {
                        i2 = 2131232247;
                    } else {
                        i2 = 2131232106;
                    }
                    if (y44Var.K1 != null) {
                        chat = li7.s1(i4).M0(Long.valueOf(y44Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    bcbVar2.a(i2, jh6.a0("CurrentGroupStickers", null, 2131751653, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        bcbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !y44Var.S2) {
                            bcbVar2.setEdit(new View.OnClickListener(this) {
                                public final q44 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    q44 q44Var = this.b;
                                    switch (b) {
                                        case 0:
                                            q44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            q44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        bcbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final q44 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                q44 q44Var = this.b;
                                switch (b) {
                                    case 0:
                                        q44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        q44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == y44Var.k1) {
                    bcbVar2.b(jh6.M0(2131746022, null), 2131232106, jh6.M0(2131752022, null), 0, 0);
                    return;
                } else if (obj == y44Var.l1) {
                    bcbVar2.a(0, jh6.M0(2131750800, null));
                    return;
                } else if (obj == y44Var.m1) {
                    bcbVar2.a(0, jh6.M0(2131746607, null));
                    return;
                } else {
                    return;
                }
            }
            d54 d54Var = (d54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    d54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = y44Var.k1;
                    } else {
                        arrayList = y44Var.l1;
                    }
                }
                if (arrayList == null) {
                    d54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    d54Var.setHeight(am.M(8.0f));
                    return;
                } else {
                    int height = y44Var.h.getHeight() - (am.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    d54Var.setHeight(i6);
                    return;
                }
            }
            d54Var.setHeight(am.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        ebb ebbVar = (ebb) view;
        ebbVar.d(document, null, this.n.get(i), null, false, false);
        ebbVar.setRecent(y44Var.k1.contains(document));
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        y44 y44Var = this.w;
        ewb ewbVar = y44Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new p44(context, true, ewbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new d54(context);
                break;
            case 2:
                bcb bcbVar = new bcb(this.c, false, false, y44Var.a2, y44Var.j2);
                bcbVar.setOnIconClickListener(new sg3(this, bcbVar, (byte) 10));
                frameLayout = bcbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                hxb.X(textView, jwb.Of, null);
                ku2.q(14.0f, 1, 2131749126, textView, null);
                linearLayout.addView(textView, b1f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(am.M(17.0f), 0, am.M(17.0f), 0);
                textView2.setGravity(17);
                ah4.w(textView2, jwb.Hi, null, 1, 14.0f);
                textView2.setBackground(awb.f(jwb.Di, 4.0f));
                textView2.setText(jh6.M0(2131752075, null).toUpperCase());
                linearLayout.addView(textView2, b1f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final q44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        q44 q44Var = this.b;
                        switch (b) {
                            case 0:
                                y44 y44Var2 = q44Var.w;
                                z34 z34Var = y44Var2.u1;
                                if (z34Var != null) {
                                    z34Var.y(y44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                y44 y44Var3 = q44Var.w;
                                int i2 = y44Var3.d1;
                                ArrayList arrayList = rx6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    li7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    q44 q44Var2 = y44Var3.z0;
                                    if (q44Var2 != null) {
                                        q44Var2.q(1, 2);
                                    }
                                    y44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = q44Var.w.Z1;
                                if (eVar instanceof hw1) {
                                    ((hw1) eVar).oa();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new lf9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new lf9(-1, y44Var.c1));
                frameLayout = view;
                break;
            case 5:
                bcb bcbVar2 = new bcb(this.c, false, false, y44Var.a2, y44Var.j2);
                bcbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final q44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        q44 q44Var = this.b;
                        switch (b) {
                            case 0:
                                y44 y44Var2 = q44Var.w;
                                z34 z34Var = y44Var2.u1;
                                if (z34Var != null) {
                                    z34Var.y(y44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                y44 y44Var3 = q44Var.w;
                                int i2 = y44Var3.d1;
                                ArrayList arrayList = rx6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    li7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    q44 q44Var2 = y44Var3.z0;
                                    if (q44Var2 != null) {
                                        q44Var2.q(1, 2);
                                    }
                                    y44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = q44Var.w.Z1;
                                if (eVar instanceof hw1) {
                                    ((hw1) eVar).oa();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = bcbVar2;
                break;
            case 6:
                w44 w44Var = new w44(y44Var, false);
                y44Var.G0 = w44Var;
                bv bvVar = new bv(y44Var, context, w44Var);
                bvVar.setPadding(am.M(8.0f), am.M(4.0f), am.M(8.0f), 0);
                bvVar.setClipToPadding(false);
                bvVar.i(new ks1((byte) 3));
                bvVar.setOnItemClickListener(new u(this, (byte) 25));
                bvVar.setLayoutParams(new lf9(-1, am.M(52.0f)));
                frameLayout = bvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = am.M(13.0f);
                int i2 = jwb.Ef;
                ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.12f, y44Var.y(i2)));
                dxb K = hxb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                hxb.j(linearLayout2, b0, K, null, ewbVar);
                n7f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final q44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        q44 q44Var = this.b;
                        switch (b) {
                            case 0:
                                y44 y44Var2 = q44Var.w;
                                z34 z34Var = y44Var2.u1;
                                if (z34Var != null) {
                                    z34Var.y(y44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                y44 y44Var3 = q44Var.w;
                                int i22 = y44Var3.d1;
                                ArrayList arrayList = rx6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    li7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    q44 q44Var2 = y44Var3.z0;
                                    if (q44Var2 != null) {
                                        q44Var2.q(1, 2);
                                    }
                                    y44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = q44Var.w.Z1;
                                if (eVar instanceof hw1) {
                                    ((hw1) eVar).oa();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231900);
                hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, b1f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                ah4.w(textView3, i2, ewbVar, 1, 11.0f);
                textView3.setText(jh6.M0(2131751712, null));
                linearLayout2.addView(textView3, b1f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, b1f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new zf9(frameLayout);
    }
}
