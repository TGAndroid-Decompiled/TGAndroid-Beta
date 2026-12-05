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
public final class k44 extends sd9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final s44 w;

    public k44(s44 s44Var, Context context) {
        this.w = s44Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return ue9Var.a instanceof td9;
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
        s44 s44Var = this.w;
        ArrayList arrayList = s44Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = s44Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = pl.q.x;
                }
                this.d = measuredWidth / pl.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = s44Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return s44Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return s44Var.G1;
                    }
                    return s44Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = s44Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = s44Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = s44Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k44.G():void");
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
    public final void t(ue9 ue9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        s44 s44Var = this.w;
        int i4 = s44Var.d1;
        int i5 = ue9Var.f;
        View view = ue9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            bbb bbbVar = (bbb) view;
                            if (sw6.d0(i4).s0) {
                                i3 = 2131750789;
                            } else {
                                i3 = 2131750790;
                            }
                            bbbVar.b(ag6.M0(i3, null), 2131232104, ag6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    yab yabVar = (yab) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    yabVar.setIsLast(z);
                    return;
                }
                bbb bbbVar2 = (bbb) view;
                bbbVar2.setHeaderOnClick(null);
                if (i == s44Var.g1) {
                    if (s44Var.h1 && s44Var.i1 == null) {
                        i2 = 0;
                    } else if (s44Var.i1 != null) {
                        i2 = 2131232245;
                    } else {
                        i2 = 2131232104;
                    }
                    if (s44Var.K1 != null) {
                        chat = kh7.s1(i4).M0(Long.valueOf(s44Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    bbbVar2.a(i2, ag6.a0("CurrentGroupStickers", null, 2131751651, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        bbbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !s44Var.S2) {
                            bbbVar2.setEdit(new View.OnClickListener(this) {
                                public final k44 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    k44 k44Var = this.b;
                                    switch (b) {
                                        case 0:
                                            k44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            k44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        bbbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final k44 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                k44 k44Var = this.b;
                                switch (b) {
                                    case 0:
                                        k44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        k44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == s44Var.k1) {
                    bbbVar2.b(ag6.M0(2131746038, null), 2131232104, ag6.M0(2131752020, null), 0, 0);
                    return;
                } else if (obj == s44Var.l1) {
                    bbbVar2.a(0, ag6.M0(2131750798, null));
                    return;
                } else if (obj == s44Var.m1) {
                    bbbVar2.a(0, ag6.M0(2131746623, null));
                    return;
                } else {
                    return;
                }
            }
            x44 x44Var = (x44) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    x44Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = s44Var.k1;
                    } else {
                        arrayList = s44Var.l1;
                    }
                }
                if (arrayList == null) {
                    x44Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    x44Var.setHeight(pl.M(8.0f));
                    return;
                } else {
                    int height = s44Var.h.getHeight() - (pl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    x44Var.setHeight(i6);
                    return;
                }
            }
            x44Var.setHeight(pl.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        eab eabVar = (eab) view;
        eabVar.d(document, null, this.n.get(i), null, false, false);
        eabVar.setRecent(s44Var.k1.contains(document));
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        s44 s44Var = this.w;
        hvb hvbVar = s44Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new j44(context, true, hvbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new x44(context);
                break;
            case 2:
                bbb bbbVar = new bbb(this.c, false, false, s44Var.a2, s44Var.j2);
                bbbVar.setOnIconClickListener(new ig3(this, bbbVar, (byte) 10));
                frameLayout = bbbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                jwb.X(textView, lvb.Of, null);
                zt2.q(14.0f, 1, 2131749142, textView, null);
                linearLayout.addView(textView, j0f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(pl.M(17.0f), 0, pl.M(17.0f), 0);
                textView2.setGravity(17);
                tg4.x(textView2, lvb.Ji, null, 1, 14.0f);
                textView2.setBackground(dvb.f(lvb.Fi, 4.0f));
                textView2.setText(ag6.M0(2131752073, null).toUpperCase());
                linearLayout.addView(textView2, j0f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final k44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        k44 k44Var = this.b;
                        switch (b) {
                            case 0:
                                s44 s44Var2 = k44Var.w;
                                t34 t34Var = s44Var2.u1;
                                if (t34Var != null) {
                                    t34Var.y(s44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                s44 s44Var3 = k44Var.w;
                                int i2 = s44Var3.d1;
                                ArrayList arrayList = sw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    kh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    k44 k44Var2 = s44Var3.z0;
                                    if (k44Var2 != null) {
                                        k44Var2.q(1, 2);
                                    }
                                    s44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = k44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new ge9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new ge9(-1, s44Var.c1));
                frameLayout = view;
                break;
            case 5:
                bbb bbbVar2 = new bbb(this.c, false, false, s44Var.a2, s44Var.j2);
                bbbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final k44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        k44 k44Var = this.b;
                        switch (b) {
                            case 0:
                                s44 s44Var2 = k44Var.w;
                                t34 t34Var = s44Var2.u1;
                                if (t34Var != null) {
                                    t34Var.y(s44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                s44 s44Var3 = k44Var.w;
                                int i2 = s44Var3.d1;
                                ArrayList arrayList = sw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    kh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    k44 k44Var2 = s44Var3.z0;
                                    if (k44Var2 != null) {
                                        k44Var2.q(1, 2);
                                    }
                                    s44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = k44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = bbbVar2;
                break;
            case 6:
                q44 q44Var = new q44(s44Var, false);
                s44Var.G0 = q44Var;
                su suVar = new su(s44Var, context, q44Var);
                suVar.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
                suVar.setClipToPadding(false);
                suVar.i(new bs1((byte) 3));
                suVar.setOnItemClickListener(new u(this, (byte) 25));
                suVar.setLayoutParams(new ge9(-1, pl.M(52.0f)));
                frameLayout = suVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = pl.M(13.0f);
                int i2 = lvb.Ef;
                ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.12f, s44Var.x(i2)));
                fwb K = jwb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                jwb.j(linearLayout2, b0, K, null, hvbVar);
                x6f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final k44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        k44 k44Var = this.b;
                        switch (b) {
                            case 0:
                                s44 s44Var2 = k44Var.w;
                                t34 t34Var = s44Var2.u1;
                                if (t34Var != null) {
                                    t34Var.y(s44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                s44 s44Var3 = k44Var.w;
                                int i22 = s44Var3.d1;
                                ArrayList arrayList = sw6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    kh7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    k44 k44Var2 = s44Var3.z0;
                                    if (k44Var2 != null) {
                                        k44Var2.q(1, 2);
                                    }
                                    s44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = k44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231899);
                jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, j0f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                tg4.x(textView3, i2, hvbVar, 1, 11.0f);
                textView3.setText(ag6.M0(2131751710, null));
                linearLayout2.addView(textView3, j0f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, j0f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new ue9(frameLayout);
    }
}
