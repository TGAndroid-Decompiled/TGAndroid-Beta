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
public final class f54 extends ai9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final n54 w;

    public f54(n54 n54Var, Context context) {
        this.w = n54Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return cj9Var.a instanceof bi9;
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
        n54 n54Var = this.w;
        ArrayList arrayList = n54Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = n54Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = bm.q.x;
                }
                this.d = measuredWidth / bm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = n54Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return n54Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return n54Var.G1;
                    }
                    return n54Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = n54Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = n54Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = n54Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f54.G():void");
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        n54 n54Var = this.w;
        int i4 = n54Var.d1;
        int i5 = cj9Var.f;
        View view = cj9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            pfb pfbVar = (pfb) view;
                            if (uz6.e0(i4).s0) {
                                i3 = 2131750788;
                            } else {
                                i3 = 2131750789;
                            }
                            pfbVar.b(wi6.M0(i3, null), 2131232110, wi6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    mfb mfbVar = (mfb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    mfbVar.setIsLast(z);
                    return;
                }
                pfb pfbVar2 = (pfb) view;
                pfbVar2.setHeaderOnClick(null);
                if (i == n54Var.g1) {
                    if (n54Var.h1 && n54Var.i1 == null) {
                        i2 = 0;
                    } else if (n54Var.i1 != null) {
                        i2 = 2131232251;
                    } else {
                        i2 = 2131232110;
                    }
                    if (n54Var.K1 != null) {
                        chat = pk7.u1(i4).M0(Long.valueOf(n54Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    pfbVar2.a(i2, wi6.a0("CurrentGroupStickers", null, 2131751650, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        pfbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !n54Var.R2) {
                            pfbVar2.setEdit(new View.OnClickListener(this) {
                                public final f54 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    f54 f54Var = this.b;
                                    switch (b) {
                                        case 0:
                                            f54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            f54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        pfbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final f54 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                f54 f54Var = this.b;
                                switch (b) {
                                    case 0:
                                        f54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        f54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == n54Var.k1) {
                    pfbVar2.b(wi6.M0(2131745956, null), 2131232110, wi6.M0(2131752019, null), 0, 0);
                    return;
                } else if (obj == n54Var.l1) {
                    pfbVar2.a(0, wi6.M0(2131750797, null));
                    return;
                } else if (obj == n54Var.m1) {
                    pfbVar2.a(0, wi6.M0(2131746541, null));
                    return;
                } else {
                    return;
                }
            }
            s54 s54Var = (s54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    s54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = n54Var.k1;
                    } else {
                        arrayList = n54Var.l1;
                    }
                }
                if (arrayList == null) {
                    s54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    s54Var.setHeight(bm.M(8.0f));
                    return;
                } else {
                    int height = n54Var.h.getHeight() - (bm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    s54Var.setHeight(i6);
                    return;
                }
            }
            s54Var.setHeight(bm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        reb rebVar = (reb) view;
        rebVar.d(document, null, this.n.get(i), null, false, false);
        rebVar.setRecent(n54Var.k1.contains(document));
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        n54 n54Var = this.w;
        k0c k0cVar = n54Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new e54(context, true, k0cVar, (byte) 0);
                break;
            case 1:
                frameLayout = new s54(context);
                break;
            case 2:
                pfb pfbVar = new pfb(this.c, false, false, n54Var.a2, n54Var.i2);
                pfbVar.setOnIconClickListener(new bh3(this, pfbVar, (byte) 10));
                frameLayout = pfbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                r1c.X(textView, p0c.If, null);
                xu2.p(14.0f, 1, 2131749068, textView, null);
                linearLayout.addView(textView, o6f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
                textView2.setGravity(17);
                xu2.s(textView2, p0c.Bi, null, 1, 14.0f);
                textView2.setBackground(g0c.f(p0c.xi, 4.0f));
                textView2.setText(wi6.M0(2131752072, null).toUpperCase());
                linearLayout.addView(textView2, o6f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final f54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        f54 f54Var = this.b;
                        switch (b) {
                            case 0:
                                n54 n54Var2 = f54Var.w;
                                o44 o44Var = n54Var2.u1;
                                if (o44Var != null) {
                                    o44Var.y(n54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                n54 n54Var3 = f54Var.w;
                                int i2 = n54Var3.d1;
                                ArrayList arrayList = uz6.e0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    pk7.u1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f54 f54Var2 = n54Var3.z0;
                                    if (f54Var2 != null) {
                                        f54Var2.q(1, 2);
                                    }
                                    n54Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = f54Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new oi9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new oi9(-1, n54Var.c1));
                frameLayout = view;
                break;
            case 5:
                pfb pfbVar2 = new pfb(this.c, false, false, n54Var.a2, n54Var.i2);
                pfbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final f54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        f54 f54Var = this.b;
                        switch (b) {
                            case 0:
                                n54 n54Var2 = f54Var.w;
                                o44 o44Var = n54Var2.u1;
                                if (o44Var != null) {
                                    o44Var.y(n54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                n54 n54Var3 = f54Var.w;
                                int i2 = n54Var3.d1;
                                ArrayList arrayList = uz6.e0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    pk7.u1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f54 f54Var2 = n54Var3.z0;
                                    if (f54Var2 != null) {
                                        f54Var2.q(1, 2);
                                    }
                                    n54Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = f54Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = pfbVar2;
                break;
            case 6:
                l54 l54Var = new l54(n54Var, false);
                n54Var.G0 = l54Var;
                cv cvVar = new cv(n54Var, context, l54Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new ej3((byte) 2));
                cvVar.setOnItemClickListener(new u(this, (byte) 25));
                cvVar.setLayoutParams(new oi9(-1, bm.M(52.0f)));
                frameLayout = cvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = bm.M(13.0f);
                int i2 = p0c.yf;
                ShapeDrawable Z = p0c.Z(M, p0c.p1(0.12f, n54Var.x(i2)));
                n1c K = r1c.K(0.12f, i2);
                linearLayout2.setBackground(Z);
                r1c.j(linearLayout2, Z, K, null, k0cVar);
                cdf.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final f54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        f54 f54Var = this.b;
                        switch (b) {
                            case 0:
                                n54 n54Var2 = f54Var.w;
                                o44 o44Var = n54Var2.u1;
                                if (o44Var != null) {
                                    o44Var.y(n54Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                n54 n54Var3 = f54Var.w;
                                int i22 = n54Var3.d1;
                                ArrayList arrayList = uz6.e0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    pk7.u1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f54 f54Var2 = n54Var3.z0;
                                    if (f54Var2 != null) {
                                        f54Var2.q(1, 2);
                                    }
                                    n54Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = f54Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231904);
                r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, o6f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                xu2.s(textView3, i2, k0cVar, 1, 11.0f);
                textView3.setText(wi6.M0(2131751709, null));
                linearLayout2.addView(textView3, o6f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, o6f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new cj9(frameLayout);
    }
}
