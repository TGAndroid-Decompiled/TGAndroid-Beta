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
public final class h94 extends to9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final p94 w;

    public h94(p94 p94Var, Context context) {
        this.w = p94Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return vp9Var.a instanceof uo9;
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
        p94 p94Var = this.w;
        ArrayList arrayList = p94Var.h1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = p94Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = cn.q.x;
                }
                this.d = measuredWidth / cn.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = p94Var.I1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return p94Var.M1;
                    }
                    if ("recent".equals(obj2)) {
                        return p94Var.J1;
                    }
                    return p94Var.K1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = p94Var.I1;
            }
            return indexOf + i2;
        }
        int i4 = p94Var.K1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = p94Var.J1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h94.G():void");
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        p94 p94Var = this.w;
        int i4 = p94Var.g1;
        int i5 = vp9Var.f;
        View view = vp9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            knb knbVar = (knb) view;
                            if (x57.e0(i4).v0) {
                                i3 = 2131750755;
                            } else {
                                i3 = 2131750756;
                            }
                            knbVar.b(xo6.M0(i3, null), 2131232111, xo6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    hnb hnbVar = (hnb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    hnbVar.setIsLast(z);
                    return;
                }
                knb knbVar2 = (knb) view;
                knbVar2.setHeaderOnClick(null);
                if (i == p94Var.j1) {
                    if (p94Var.k1 && p94Var.l1 == null) {
                        i2 = 0;
                    } else if (p94Var.l1 != null) {
                        i2 = 2131232252;
                    } else {
                        i2 = 2131232111;
                    }
                    if (p94Var.N1 != null) {
                        chat = pq7.v1(i4).N0(Long.valueOf(p94Var.N1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    knbVar2.a(i2, xo6.a0("CurrentGroupStickers", null, 2131751617, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        knbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !p94Var.U2) {
                            knbVar2.setEdit(new View.OnClickListener(this) {
                                public final h94 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    h94 h94Var = this.b;
                                    switch (b) {
                                        case 0:
                                            h94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            h94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        knbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final h94 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                h94 h94Var = this.b;
                                switch (b) {
                                    case 0:
                                        h94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        h94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == p94Var.n1) {
                    knbVar2.b(xo6.M0(2131745925, null), 2131232111, xo6.M0(2131751986, null), 0, 0);
                    return;
                } else if (obj == p94Var.o1) {
                    knbVar2.a(0, xo6.M0(2131750764, null));
                    return;
                } else if (obj == p94Var.p1) {
                    knbVar2.a(0, xo6.M0(2131746510, null));
                    return;
                } else {
                    return;
                }
            }
            u94 u94Var = (u94) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    u94Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = p94Var.n1;
                    } else {
                        arrayList = p94Var.o1;
                    }
                }
                if (arrayList == null) {
                    u94Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    u94Var.setHeight(cn.M(8.0f));
                    return;
                } else {
                    int height = p94Var.h.getHeight() - (cn.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    u94Var.setHeight(i6);
                    return;
                }
            }
            u94Var.setHeight(cn.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        mmb mmbVar = (mmb) view;
        mmbVar.d(document, null, this.n.get(i), null, false, false);
        mmbVar.setRecent(p94Var.n1.contains(document));
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        p94 p94Var = this.w;
        h8c h8cVar = p94Var.d2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new g94(context, true, h8cVar, (byte) 0);
                break;
            case 1:
                frameLayout = new u94(context);
                break;
            case 2:
                knb knbVar = new knb(this.c, false, false, p94Var.d2, p94Var.l2);
                knbVar.setOnIconClickListener(new yk3(this, knbVar, (byte) 10));
                frameLayout = knbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                n9c.X(textView, l8c.If, null);
                ax2.q(14.0f, 1, 2131749035, textView, null);
                linearLayout.addView(textView, mgf.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(cn.M(17.0f), 0, cn.M(17.0f), 0);
                textView2.setGravity(17);
                rl4.w(textView2, l8c.Bi, null, 1, 14.0f);
                textView2.setBackground(d8c.f(l8c.xi, 4.0f));
                textView2.setText(xo6.M0(2131752039, null).toUpperCase());
                linearLayout.addView(textView2, mgf.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final h94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        h94 h94Var = this.b;
                        switch (b) {
                            case 0:
                                p94 p94Var2 = h94Var.w;
                                q84 q84Var = p94Var2.x1;
                                if (q84Var != null) {
                                    q84Var.y(p94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                p94 p94Var3 = h94Var.w;
                                int i2 = p94Var3.g1;
                                ArrayList arrayList = x57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    pq7.v1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h94 h94Var2 = p94Var3.C0;
                                    if (h94Var2 != null) {
                                        h94Var2.q(1, 2);
                                    }
                                    p94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = h94Var.w.c2;
                                if (eVar instanceof yx1) {
                                    ((yx1) eVar).ua();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new hp9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new hp9(-1, p94Var.f1));
                frameLayout = view;
                break;
            case 5:
                knb knbVar2 = new knb(this.c, false, false, p94Var.d2, p94Var.l2);
                knbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final h94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        h94 h94Var = this.b;
                        switch (b) {
                            case 0:
                                p94 p94Var2 = h94Var.w;
                                q84 q84Var = p94Var2.x1;
                                if (q84Var != null) {
                                    q84Var.y(p94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                p94 p94Var3 = h94Var.w;
                                int i2 = p94Var3.g1;
                                ArrayList arrayList = x57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    pq7.v1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h94 h94Var2 = p94Var3.C0;
                                    if (h94Var2 != null) {
                                        h94Var2.q(1, 2);
                                    }
                                    p94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = h94Var.w.c2;
                                if (eVar instanceof yx1) {
                                    ((yx1) eVar).ua();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = knbVar2;
                break;
            case 6:
                n94 n94Var = new n94(p94Var, false);
                p94Var.J0 = n94Var;
                ew ewVar = new ew(p94Var, context, n94Var);
                ewVar.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                ewVar.setClipToPadding(false);
                ewVar.i(new ym3((byte) 2));
                ewVar.setOnItemClickListener(new t(this, (byte) 26));
                ewVar.setLayoutParams(new hp9(-1, cn.M(52.0f)));
                frameLayout = ewVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = cn.M(13.0f);
                int i2 = l8c.yf;
                ShapeDrawable Z = l8c.Z(M, l8c.q1(0.12f, p94Var.y(i2)));
                j9c K = n9c.K(0.12f, i2);
                linearLayout2.setBackground(Z);
                n9c.j(linearLayout2, Z, K, null, h8cVar);
                anf.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final h94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        h94 h94Var = this.b;
                        switch (b) {
                            case 0:
                                p94 p94Var2 = h94Var.w;
                                q84 q84Var = p94Var2.x1;
                                if (q84Var != null) {
                                    q84Var.y(p94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                p94 p94Var3 = h94Var.w;
                                int i22 = p94Var3.g1;
                                ArrayList arrayList = x57.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    pq7.v1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h94 h94Var2 = p94Var3.C0;
                                    if (h94Var2 != null) {
                                        h94Var2.q(1, 2);
                                    }
                                    p94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = h94Var.w.c2;
                                if (eVar instanceof yx1) {
                                    ((yx1) eVar).ua();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231905);
                n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, mgf.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                rl4.w(textView3, i2, h8cVar, 1, 11.0f);
                textView3.setText(xo6.M0(2131751676, null));
                linearLayout2.addView(textView3, mgf.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, mgf.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new vp9(frameLayout);
    }
}
