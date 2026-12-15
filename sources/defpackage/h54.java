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
public final class h54 extends dg9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final p54 w;

    public h54(p54 p54Var, Context context) {
        this.w = p54Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return fh9Var.a instanceof eg9;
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
        p54 p54Var = this.w;
        ArrayList arrayList = p54Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = p54Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = bm.q.x;
                }
                this.d = measuredWidth / bm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = p54Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return p54Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return p54Var.G1;
                    }
                    return p54Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = p54Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = p54Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = p54Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h54.G():void");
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
    public final void t(fh9 fh9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        p54 p54Var = this.w;
        int i4 = p54Var.d1;
        int i5 = fh9Var.f;
        View view = fh9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            sdb sdbVar = (sdb) view;
                            if (qy6.d0(i4).s0) {
                                i3 = 2131750791;
                            } else {
                                i3 = 2131750792;
                            }
                            sdbVar.b(ii6.M0(i3, null), 2131232106, ii6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    pdb pdbVar = (pdb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    pdbVar.setIsLast(z);
                    return;
                }
                sdb sdbVar2 = (sdb) view;
                sdbVar2.setHeaderOnClick(null);
                if (i == p54Var.g1) {
                    if (p54Var.h1 && p54Var.i1 == null) {
                        i2 = 0;
                    } else if (p54Var.i1 != null) {
                        i2 = 2131232247;
                    } else {
                        i2 = 2131232106;
                    }
                    if (p54Var.K1 != null) {
                        chat = mj7.s1(i4).M0(Long.valueOf(p54Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    sdbVar2.a(i2, ii6.a0("CurrentGroupStickers", null, 2131751653, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        sdbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !p54Var.S2) {
                            sdbVar2.setEdit(new View.OnClickListener(this) {
                                public final h54 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    h54 h54Var = this.b;
                                    switch (b) {
                                        case 0:
                                            h54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            h54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        sdbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final h54 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                h54 h54Var = this.b;
                                switch (b) {
                                    case 0:
                                        h54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        h54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == p54Var.k1) {
                    sdbVar2.b(ii6.M0(2131746006, null), 2131232106, ii6.M0(2131752022, null), 0, 0);
                    return;
                } else if (obj == p54Var.l1) {
                    sdbVar2.a(0, ii6.M0(2131750800, null));
                    return;
                } else if (obj == p54Var.m1) {
                    sdbVar2.a(0, ii6.M0(2131746591, null));
                    return;
                } else {
                    return;
                }
            }
            u54 u54Var = (u54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    u54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = p54Var.k1;
                    } else {
                        arrayList = p54Var.l1;
                    }
                }
                if (arrayList == null) {
                    u54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    u54Var.setHeight(bm.M(8.0f));
                    return;
                } else {
                    int height = p54Var.h.getHeight() - (bm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    u54Var.setHeight(i6);
                    return;
                }
            }
            u54Var.setHeight(bm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        vcb vcbVar = (vcb) view;
        vcbVar.d(document, null, this.n.get(i), null, false, false);
        vcbVar.setRecent(p54Var.k1.contains(document));
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        p54 p54Var = this.w;
        ayb aybVar = p54Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new g54(context, true, aybVar, (byte) 0);
                break;
            case 1:
                frameLayout = new u54(context);
                break;
            case 2:
                sdb sdbVar = new sdb(this.c, false, false, p54Var.a2, p54Var.j2);
                sdbVar.setOnIconClickListener(new eh3(this, sdbVar, (byte) 10));
                frameLayout = sdbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                gzb.X(textView, eyb.If, null);
                zu2.p(14.0f, 1, 2131749117, textView, null);
                linearLayout.addView(textView, j3f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
                textView2.setGravity(17);
                zu2.s(textView2, eyb.Bi, null, 1, 14.0f);
                textView2.setBackground(wxb.f(eyb.xi, 4.0f));
                textView2.setText(ii6.M0(2131752075, null).toUpperCase());
                linearLayout.addView(textView2, j3f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final h54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        h54 h54Var = this.b;
                        switch (b) {
                            case 0:
                                p54 p54Var2 = h54Var.w;
                                q44 q44Var = p54Var2.u1;
                                if (q44Var != null) {
                                    q44Var.y(p54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                p54 p54Var3 = h54Var.w;
                                int i2 = p54Var3.d1;
                                ArrayList arrayList = qy6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    mj7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h54 h54Var2 = p54Var3.z0;
                                    if (h54Var2 != null) {
                                        h54Var2.q(1, 2);
                                    }
                                    p54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = h54Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).ka();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new rg9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new rg9(-1, p54Var.c1));
                frameLayout = view;
                break;
            case 5:
                sdb sdbVar2 = new sdb(this.c, false, false, p54Var.a2, p54Var.j2);
                sdbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final h54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        h54 h54Var = this.b;
                        switch (b) {
                            case 0:
                                p54 p54Var2 = h54Var.w;
                                q44 q44Var = p54Var2.u1;
                                if (q44Var != null) {
                                    q44Var.y(p54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                p54 p54Var3 = h54Var.w;
                                int i2 = p54Var3.d1;
                                ArrayList arrayList = qy6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    mj7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h54 h54Var2 = p54Var3.z0;
                                    if (h54Var2 != null) {
                                        h54Var2.q(1, 2);
                                    }
                                    p54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = h54Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).ka();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = sdbVar2;
                break;
            case 6:
                n54 n54Var = new n54(p54Var, false);
                p54Var.G0 = n54Var;
                cv cvVar = new cv(p54Var, context, n54Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new js1((byte) 3));
                cvVar.setOnItemClickListener(new u(this, (byte) 25));
                cvVar.setLayoutParams(new rg9(-1, bm.M(52.0f)));
                frameLayout = cvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = bm.M(13.0f);
                int i2 = eyb.yf;
                ShapeDrawable Y = eyb.Y(M, eyb.p1(0.12f, p54Var.y(i2)));
                czb K = gzb.K(0.12f, i2);
                linearLayout2.setBackground(Y);
                gzb.j(linearLayout2, Y, K, null, aybVar);
                t9f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final h54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        h54 h54Var = this.b;
                        switch (b) {
                            case 0:
                                p54 p54Var2 = h54Var.w;
                                q44 q44Var = p54Var2.u1;
                                if (q44Var != null) {
                                    q44Var.y(p54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                p54 p54Var3 = h54Var.w;
                                int i22 = p54Var3.d1;
                                ArrayList arrayList = qy6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    mj7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h54 h54Var2 = p54Var3.z0;
                                    if (h54Var2 != null) {
                                        h54Var2.q(1, 2);
                                    }
                                    p54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = h54Var.w.Z1;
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
                gzb.s(imageView, i2, aybVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, j3f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                zu2.s(textView3, i2, aybVar, 1, 11.0f);
                textView3.setText(ii6.M0(2131751712, null));
                linearLayout2.addView(textView3, j3f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, j3f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new fh9(frameLayout);
    }
}
