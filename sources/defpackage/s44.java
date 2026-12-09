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
public final class s44 extends gf9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final a54 w;

    public s44(a54 a54Var, Context context) {
        this.w = a54Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return ig9Var.a instanceof hf9;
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
        a54 a54Var = this.w;
        ArrayList arrayList = a54Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = a54Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = bm.q.x;
                }
                this.d = measuredWidth / bm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = a54Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return a54Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return a54Var.G1;
                    }
                    return a54Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = a54Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = a54Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = a54Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s44.G():void");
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
    public final void t(ig9 ig9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        a54 a54Var = this.w;
        int i4 = a54Var.d1;
        int i5 = ig9Var.f;
        View view = ig9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            fcb fcbVar = (fcb) view;
                            if (dy6.d0(i4).s0) {
                                i3 = 2131750790;
                            } else {
                                i3 = 2131750791;
                            }
                            fcbVar.b(kh6.M0(i3, null), 2131232106, kh6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    ccb ccbVar = (ccb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    ccbVar.setIsLast(z);
                    return;
                }
                fcb fcbVar2 = (fcb) view;
                fcbVar2.setHeaderOnClick(null);
                if (i == a54Var.g1) {
                    if (a54Var.h1 && a54Var.i1 == null) {
                        i2 = 0;
                    } else if (a54Var.i1 != null) {
                        i2 = 2131232247;
                    } else {
                        i2 = 2131232106;
                    }
                    if (a54Var.K1 != null) {
                        chat = xi7.s1(i4).M0(Long.valueOf(a54Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    fcbVar2.a(i2, kh6.a0("CurrentGroupStickers", null, 2131751652, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        fcbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !a54Var.S2) {
                            fcbVar2.setEdit(new View.OnClickListener(this) {
                                public final s44 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    s44 s44Var = this.b;
                                    switch (b) {
                                        case 0:
                                            s44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            s44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        fcbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final s44 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                s44 s44Var = this.b;
                                switch (b) {
                                    case 0:
                                        s44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        s44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == a54Var.k1) {
                    fcbVar2.b(kh6.M0(2131746030, null), 2131232106, kh6.M0(2131752021, null), 0, 0);
                    return;
                } else if (obj == a54Var.l1) {
                    fcbVar2.a(0, kh6.M0(2131750799, null));
                    return;
                } else if (obj == a54Var.m1) {
                    fcbVar2.a(0, kh6.M0(2131746615, null));
                    return;
                } else {
                    return;
                }
            }
            f54 f54Var = (f54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    f54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = a54Var.k1;
                    } else {
                        arrayList = a54Var.l1;
                    }
                }
                if (arrayList == null) {
                    f54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    f54Var.setHeight(bm.M(8.0f));
                    return;
                } else {
                    int height = a54Var.h.getHeight() - (bm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    f54Var.setHeight(i6);
                    return;
                }
            }
            f54Var.setHeight(bm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        ibb ibbVar = (ibb) view;
        ibbVar.d(document, null, this.n.get(i), null, false, false);
        ibbVar.setRecent(a54Var.k1.contains(document));
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        a54 a54Var = this.w;
        iwb iwbVar = a54Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new r44(context, true, iwbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new f54(context);
                break;
            case 2:
                fcb fcbVar = new fcb(this.c, false, false, a54Var.a2, a54Var.j2);
                fcbVar.setOnIconClickListener(new tg3(this, fcbVar, (byte) 10));
                frameLayout = fcbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                lxb.X(textView, nwb.Of, null);
                lu2.q(14.0f, 1, 2131749134, textView, null);
                linearLayout.addView(textView, k1f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
                textView2.setGravity(17);
                bh4.w(textView2, nwb.Hi, null, 1, 14.0f);
                textView2.setBackground(ewb.f(nwb.Di, 4.0f));
                textView2.setText(kh6.M0(2131752074, null).toUpperCase());
                linearLayout.addView(textView2, k1f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final s44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        s44 s44Var = this.b;
                        switch (b) {
                            case 0:
                                a54 a54Var2 = s44Var.w;
                                b44 b44Var = a54Var2.u1;
                                if (b44Var != null) {
                                    b44Var.y(a54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                a54 a54Var3 = s44Var.w;
                                int i2 = a54Var3.d1;
                                ArrayList arrayList = dy6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    xi7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s44 s44Var2 = a54Var3.z0;
                                    if (s44Var2 != null) {
                                        s44Var2.q(1, 2);
                                    }
                                    a54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = s44Var.w.Z1;
                                if (eVar instanceof kw1) {
                                    ((kw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new uf9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new uf9(-1, a54Var.c1));
                frameLayout = view;
                break;
            case 5:
                fcb fcbVar2 = new fcb(this.c, false, false, a54Var.a2, a54Var.j2);
                fcbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final s44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        s44 s44Var = this.b;
                        switch (b) {
                            case 0:
                                a54 a54Var2 = s44Var.w;
                                b44 b44Var = a54Var2.u1;
                                if (b44Var != null) {
                                    b44Var.y(a54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                a54 a54Var3 = s44Var.w;
                                int i2 = a54Var3.d1;
                                ArrayList arrayList = dy6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    xi7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s44 s44Var2 = a54Var3.z0;
                                    if (s44Var2 != null) {
                                        s44Var2.q(1, 2);
                                    }
                                    a54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = s44Var.w.Z1;
                                if (eVar instanceof kw1) {
                                    ((kw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = fcbVar2;
                break;
            case 6:
                y44 y44Var = new y44(a54Var, false);
                a54Var.G0 = y44Var;
                cv cvVar = new cv(a54Var, context, y44Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new ms1((byte) 3));
                cvVar.setOnItemClickListener(new u(this, (byte) 25));
                cvVar.setLayoutParams(new uf9(-1, bm.M(52.0f)));
                frameLayout = cvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = bm.M(13.0f);
                int i2 = nwb.Ef;
                ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.12f, a54Var.y(i2)));
                hxb K = lxb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                lxb.j(linearLayout2, b0, K, null, iwbVar);
                w7f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final s44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        s44 s44Var = this.b;
                        switch (b) {
                            case 0:
                                a54 a54Var2 = s44Var.w;
                                b44 b44Var = a54Var2.u1;
                                if (b44Var != null) {
                                    b44Var.y(a54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                a54 a54Var3 = s44Var.w;
                                int i22 = a54Var3.d1;
                                ArrayList arrayList = dy6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    xi7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s44 s44Var2 = a54Var3.z0;
                                    if (s44Var2 != null) {
                                        s44Var2.q(1, 2);
                                    }
                                    a54Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = s44Var.w.Z1;
                                if (eVar instanceof kw1) {
                                    ((kw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231900);
                lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, k1f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                bh4.w(textView3, i2, iwbVar, 1, 11.0f);
                textView3.setText(kh6.M0(2131751711, null));
                linearLayout2.addView(textView3, k1f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, k1f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new ig9(frameLayout);
    }
}
