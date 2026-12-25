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
public final class f94 extends tn9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final n94 w;

    public f94(n94 n94Var, Context context) {
        this.w = n94Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return vo9Var.a instanceof un9;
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
        n94 n94Var = this.w;
        ArrayList arrayList = n94Var.h1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = n94Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = cn.q.x;
                }
                this.d = measuredWidth / cn.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = n94Var.I1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return n94Var.M1;
                    }
                    if ("recent".equals(obj2)) {
                        return n94Var.J1;
                    }
                    return n94Var.K1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = n94Var.I1;
            }
            return indexOf + i2;
        }
        int i4 = n94Var.K1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = n94Var.J1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f94.G():void");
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        n94 n94Var = this.w;
        int i4 = n94Var.g1;
        int i5 = vo9Var.f;
        View view = vo9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            lmb lmbVar = (lmb) view;
                            if (i57.e0(i4).v0) {
                                i3 = 2131750755;
                            } else {
                                i3 = 2131750756;
                            }
                            lmbVar.b(uo6.M0(i3, null), 2131232111, uo6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    imb imbVar = (imb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    imbVar.setIsLast(z);
                    return;
                }
                lmb lmbVar2 = (lmb) view;
                lmbVar2.setHeaderOnClick(null);
                if (i == n94Var.j1) {
                    if (n94Var.k1 && n94Var.l1 == null) {
                        i2 = 0;
                    } else if (n94Var.l1 != null) {
                        i2 = 2131232252;
                    } else {
                        i2 = 2131232111;
                    }
                    if (n94Var.N1 != null) {
                        chat = cq7.w1(i4).O0(Long.valueOf(n94Var.N1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    lmbVar2.a(i2, uo6.a0("CurrentGroupStickers", null, 2131751617, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        lmbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !n94Var.U2) {
                            lmbVar2.setEdit(new View.OnClickListener(this) {
                                public final f94 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    f94 f94Var = this.b;
                                    switch (b) {
                                        case 0:
                                            f94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            f94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        lmbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final f94 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                f94 f94Var = this.b;
                                switch (b) {
                                    case 0:
                                        f94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        f94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == n94Var.n1) {
                    lmbVar2.b(uo6.M0(2131745928, null), 2131232111, uo6.M0(2131751986, null), 0, 0);
                    return;
                } else if (obj == n94Var.o1) {
                    lmbVar2.a(0, uo6.M0(2131750764, null));
                    return;
                } else if (obj == n94Var.p1) {
                    lmbVar2.a(0, uo6.M0(2131746513, null));
                    return;
                } else {
                    return;
                }
            }
            s94 s94Var = (s94) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    s94Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = n94Var.n1;
                    } else {
                        arrayList = n94Var.o1;
                    }
                }
                if (arrayList == null) {
                    s94Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    s94Var.setHeight(cn.M(8.0f));
                    return;
                } else {
                    int height = n94Var.h.getHeight() - (cn.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    s94Var.setHeight(i6);
                    return;
                }
            }
            s94Var.setHeight(cn.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        nlb nlbVar = (nlb) view;
        nlbVar.d(document, null, this.n.get(i), null, false, false);
        nlbVar.setRecent(n94Var.n1.contains(document));
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        n94 n94Var = this.w;
        z6c z6cVar = n94Var.d2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new e94(context, true, z6cVar, (byte) 0);
                break;
            case 1:
                frameLayout = new s94(context);
                break;
            case 2:
                lmb lmbVar = new lmb(this.c, false, false, n94Var.d2, n94Var.l2);
                lmbVar.setOnIconClickListener(new wk3(this, lmbVar, (byte) 10));
                frameLayout = lmbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                f8c.X(textView, d7c.If, null);
                yw2.q(14.0f, 1, 2131749038, textView, null);
                linearLayout.addView(textView, eff.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(cn.M(17.0f), 0, cn.M(17.0f), 0);
                textView2.setGravity(17);
                pl4.w(textView2, d7c.Bi, null, 1, 14.0f);
                textView2.setBackground(v6c.f(d7c.xi, 4.0f));
                textView2.setText(uo6.M0(2131752039, null).toUpperCase());
                linearLayout.addView(textView2, eff.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final f94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        f94 f94Var = this.b;
                        switch (b) {
                            case 0:
                                n94 n94Var2 = f94Var.w;
                                o84 o84Var = n94Var2.x1;
                                if (o84Var != null) {
                                    o84Var.y(n94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                n94 n94Var3 = f94Var.w;
                                int i2 = n94Var3.g1;
                                ArrayList arrayList = i57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    cq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f94 f94Var2 = n94Var3.C0;
                                    if (f94Var2 != null) {
                                        f94Var2.q(1, 2);
                                    }
                                    n94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = f94Var.w.c2;
                                if (eVar instanceof wx1) {
                                    ((wx1) eVar).va();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new ho9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new ho9(-1, n94Var.f1));
                frameLayout = view;
                break;
            case 5:
                lmb lmbVar2 = new lmb(this.c, false, false, n94Var.d2, n94Var.l2);
                lmbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final f94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        f94 f94Var = this.b;
                        switch (b) {
                            case 0:
                                n94 n94Var2 = f94Var.w;
                                o84 o84Var = n94Var2.x1;
                                if (o84Var != null) {
                                    o84Var.y(n94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                n94 n94Var3 = f94Var.w;
                                int i2 = n94Var3.g1;
                                ArrayList arrayList = i57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    cq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f94 f94Var2 = n94Var3.C0;
                                    if (f94Var2 != null) {
                                        f94Var2.q(1, 2);
                                    }
                                    n94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = f94Var.w.c2;
                                if (eVar instanceof wx1) {
                                    ((wx1) eVar).va();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = lmbVar2;
                break;
            case 6:
                l94 l94Var = new l94(n94Var, false);
                n94Var.J0 = l94Var;
                ew ewVar = new ew(n94Var, context, l94Var);
                ewVar.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                ewVar.setClipToPadding(false);
                ewVar.i(new wm3((byte) 2));
                ewVar.setOnItemClickListener(new t(this, (byte) 26));
                ewVar.setLayoutParams(new ho9(-1, cn.M(52.0f)));
                frameLayout = ewVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = cn.M(13.0f);
                int i2 = d7c.yf;
                ShapeDrawable Z = d7c.Z(M, d7c.q1(0.12f, n94Var.y(i2)));
                b8c K = f8c.K(0.12f, i2);
                linearLayout2.setBackground(Z);
                f8c.j(linearLayout2, Z, K, null, z6cVar);
                slf.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final f94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        f94 f94Var = this.b;
                        switch (b) {
                            case 0:
                                n94 n94Var2 = f94Var.w;
                                o84 o84Var = n94Var2.x1;
                                if (o84Var != null) {
                                    o84Var.y(n94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                n94 n94Var3 = f94Var.w;
                                int i22 = n94Var3.g1;
                                ArrayList arrayList = i57.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    cq7.w1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f94 f94Var2 = n94Var3.C0;
                                    if (f94Var2 != null) {
                                        f94Var2.q(1, 2);
                                    }
                                    n94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = f94Var.w.c2;
                                if (eVar instanceof wx1) {
                                    ((wx1) eVar).va();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231905);
                f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, eff.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                pl4.w(textView3, i2, z6cVar, 1, 11.0f);
                textView3.setText(uo6.M0(2131751676, null));
                linearLayout2.addView(textView3, eff.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, eff.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new vo9(frameLayout);
    }
}
