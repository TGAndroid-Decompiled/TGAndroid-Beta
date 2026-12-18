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
public final class a84 extends an9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final i84 w;

    public a84(i84 i84Var, Context context) {
        this.w = i84Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return co9Var.a instanceof bn9;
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
        i84 i84Var = this.w;
        ArrayList arrayList = i84Var.h1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = i84Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = cm.q.x;
                }
                this.d = measuredWidth / cm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = i84Var.I1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return i84Var.M1;
                    }
                    if ("recent".equals(obj2)) {
                        return i84Var.J1;
                    }
                    return i84Var.K1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = i84Var.I1;
            }
            return indexOf + i2;
        }
        int i4 = i84Var.K1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = i84Var.J1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a84.G():void");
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
    public final void t(co9 co9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        i84 i84Var = this.w;
        int i4 = i84Var.g1;
        int i5 = co9Var.f;
        View view = co9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            mlb mlbVar = (mlb) view;
                            if (l47.d0(i4).v0) {
                                i3 = 2131750791;
                            } else {
                                i3 = 2131750792;
                            }
                            mlbVar.b(on6.M0(i3, null), 2131232110, on6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    jlb jlbVar = (jlb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    jlbVar.setIsLast(z);
                    return;
                }
                mlb mlbVar2 = (mlb) view;
                mlbVar2.setHeaderOnClick(null);
                if (i == i84Var.j1) {
                    if (i84Var.k1 && i84Var.l1 == null) {
                        i2 = 0;
                    } else if (i84Var.l1 != null) {
                        i2 = 2131232251;
                    } else {
                        i2 = 2131232110;
                    }
                    if (i84Var.N1 != null) {
                        chat = ep7.s1(i4).M0(Long.valueOf(i84Var.N1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    mlbVar2.a(i2, on6.a0("CurrentGroupStickers", null, 2131751653, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mlbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !i84Var.U2) {
                            mlbVar2.setEdit(new View.OnClickListener(this) {
                                public final a84 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    a84 a84Var = this.b;
                                    switch (b) {
                                        case 0:
                                            a84Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            a84Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        mlbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final a84 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                a84 a84Var = this.b;
                                switch (b) {
                                    case 0:
                                        a84Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        a84Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == i84Var.n1) {
                    mlbVar2.b(on6.M0(2131745970, null), 2131232110, on6.M0(2131752022, null), 0, 0);
                    return;
                } else if (obj == i84Var.o1) {
                    mlbVar2.a(0, on6.M0(2131750800, null));
                    return;
                } else if (obj == i84Var.p1) {
                    mlbVar2.a(0, on6.M0(2131746555, null));
                    return;
                } else {
                    return;
                }
            }
            n84 n84Var = (n84) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    n84Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = i84Var.n1;
                    } else {
                        arrayList = i84Var.o1;
                    }
                }
                if (arrayList == null) {
                    n84Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    n84Var.setHeight(cm.M(8.0f));
                    return;
                } else {
                    int height = i84Var.h.getHeight() - (cm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    n84Var.setHeight(i6);
                    return;
                }
            }
            n84Var.setHeight(cm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        pkb pkbVar = (pkb) view;
        pkbVar.d(document, null, this.n.get(i), null, false, false);
        pkbVar.setRecent(i84Var.n1.contains(document));
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        i84 i84Var = this.w;
        f6c f6cVar = i84Var.d2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new z74(context, true, f6cVar, (byte) 0);
                break;
            case 1:
                frameLayout = new n84(context);
                break;
            case 2:
                mlb mlbVar = new mlb(this.c, false, false, i84Var.d2, i84Var.l2);
                mlbVar.setOnIconClickListener(new tj3(this, mlbVar, (byte) 10));
                frameLayout = mlbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                m7c.X(textView, j6c.If, null);
                xv2.q(14.0f, 1, 2131749081, textView, null);
                linearLayout.addView(textView, zdf.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(cm.M(17.0f), 0, cm.M(17.0f), 0);
                textView2.setGravity(17);
                nk4.w(textView2, j6c.Bi, null, 1, 14.0f);
                textView2.setBackground(b6c.f(j6c.xi, 4.0f));
                textView2.setText(on6.M0(2131752075, null).toUpperCase());
                linearLayout.addView(textView2, zdf.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final a84 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a84 a84Var = this.b;
                        switch (b) {
                            case 0:
                                i84 i84Var2 = a84Var.w;
                                j74 j74Var = i84Var2.x1;
                                if (j74Var != null) {
                                    j74Var.y(i84Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                i84 i84Var3 = a84Var.w;
                                int i2 = i84Var3.g1;
                                ArrayList arrayList = l47.d0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    ep7.s1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    a84 a84Var2 = i84Var3.C0;
                                    if (a84Var2 != null) {
                                        a84Var2.q(1, 2);
                                    }
                                    i84Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = a84Var.w.c2;
                                if (eVar instanceof zw1) {
                                    ((zw1) eVar).ra();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new on9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new on9(-1, i84Var.f1));
                frameLayout = view;
                break;
            case 5:
                mlb mlbVar2 = new mlb(this.c, false, false, i84Var.d2, i84Var.l2);
                mlbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final a84 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        a84 a84Var = this.b;
                        switch (b) {
                            case 0:
                                i84 i84Var2 = a84Var.w;
                                j74 j74Var = i84Var2.x1;
                                if (j74Var != null) {
                                    j74Var.y(i84Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                i84 i84Var3 = a84Var.w;
                                int i2 = i84Var3.g1;
                                ArrayList arrayList = l47.d0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    ep7.s1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    a84 a84Var2 = i84Var3.C0;
                                    if (a84Var2 != null) {
                                        a84Var2.q(1, 2);
                                    }
                                    i84Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = a84Var.w.c2;
                                if (eVar instanceof zw1) {
                                    ((zw1) eVar).ra();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = mlbVar2;
                break;
            case 6:
                g84 g84Var = new g84(i84Var, false);
                i84Var.J0 = g84Var;
                ev evVar = new ev(i84Var, context, g84Var);
                evVar.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), 0);
                evVar.setClipToPadding(false);
                evVar.i(new bt1((byte) 3));
                evVar.setOnItemClickListener(new t(this, (byte) 25));
                evVar.setLayoutParams(new on9(-1, cm.M(52.0f)));
                frameLayout = evVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = cm.M(13.0f);
                int i2 = j6c.yf;
                ShapeDrawable Y = j6c.Y(M, j6c.p1(0.12f, i84Var.x(i2)));
                i7c K = m7c.K(0.12f, i2);
                linearLayout2.setBackground(Y);
                m7c.j(linearLayout2, Y, K, null, f6cVar);
                nkf.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final a84 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        a84 a84Var = this.b;
                        switch (b) {
                            case 0:
                                i84 i84Var2 = a84Var.w;
                                j74 j74Var = i84Var2.x1;
                                if (j74Var != null) {
                                    j74Var.y(i84Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                i84 i84Var3 = a84Var.w;
                                int i22 = i84Var3.g1;
                                ArrayList arrayList = l47.d0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    ep7.s1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    a84 a84Var2 = i84Var3.C0;
                                    if (a84Var2 != null) {
                                        a84Var2.q(1, 2);
                                    }
                                    i84Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = a84Var.w.c2;
                                if (eVar instanceof zw1) {
                                    ((zw1) eVar).ra();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231904);
                m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, zdf.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                nk4.w(textView3, i2, f6cVar, 1, 11.0f);
                textView3.setText(on6.M0(2131751712, null));
                linearLayout2.addView(textView3, zdf.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, zdf.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new co9(frameLayout);
    }
}
