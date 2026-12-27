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
public final class b94 extends no9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final j94 w;

    public b94(j94 j94Var, Context context) {
        this.w = j94Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return pp9Var.a instanceof oo9;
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
        j94 j94Var = this.w;
        ArrayList arrayList = j94Var.h1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = j94Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = an.q.x;
                }
                this.d = measuredWidth / an.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = j94Var.I1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return j94Var.M1;
                    }
                    if ("recent".equals(obj2)) {
                        return j94Var.J1;
                    }
                    return j94Var.K1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = j94Var.I1;
            }
            return indexOf + i2;
        }
        int i4 = j94Var.K1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = j94Var.J1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b94.G():void");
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
    public final void t(pp9 pp9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        j94 j94Var = this.w;
        int i4 = j94Var.g1;
        int i5 = pp9Var.f;
        View view = pp9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            dnb dnbVar = (dnb) view;
                            if (q57.e0(i4).v0) {
                                i3 = 2131750755;
                            } else {
                                i3 = 2131750756;
                            }
                            dnbVar.b(qo6.M0(i3, null), 2131232111, qo6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    anb anbVar = (anb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    anbVar.setIsLast(z);
                    return;
                }
                dnb dnbVar2 = (dnb) view;
                dnbVar2.setHeaderOnClick(null);
                if (i == j94Var.j1) {
                    if (j94Var.k1 && j94Var.l1 == null) {
                        i2 = 0;
                    } else if (j94Var.l1 != null) {
                        i2 = 2131232252;
                    } else {
                        i2 = 2131232111;
                    }
                    if (j94Var.N1 != null) {
                        chat = kq7.w1(i4).O0(Long.valueOf(j94Var.N1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    dnbVar2.a(i2, qo6.a0("CurrentGroupStickers", null, 2131751617, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        dnbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !j94Var.U2) {
                            dnbVar2.setEdit(new View.OnClickListener(this) {
                                public final b94 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    b94 b94Var = this.b;
                                    switch (b) {
                                        case 0:
                                            b94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            b94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        dnbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final b94 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                b94 b94Var = this.b;
                                switch (b) {
                                    case 0:
                                        b94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        b94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == j94Var.n1) {
                    dnbVar2.b(qo6.M0(2131745928, null), 2131232111, qo6.M0(2131751986, null), 0, 0);
                    return;
                } else if (obj == j94Var.o1) {
                    dnbVar2.a(0, qo6.M0(2131750764, null));
                    return;
                } else if (obj == j94Var.p1) {
                    dnbVar2.a(0, qo6.M0(2131746513, null));
                    return;
                } else {
                    return;
                }
            }
            o94 o94Var = (o94) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    o94Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = j94Var.n1;
                    } else {
                        arrayList = j94Var.o1;
                    }
                }
                if (arrayList == null) {
                    o94Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    o94Var.setHeight(an.M(8.0f));
                    return;
                } else {
                    int height = j94Var.h.getHeight() - (an.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    o94Var.setHeight(i6);
                    return;
                }
            }
            o94Var.setHeight(an.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        fmb fmbVar = (fmb) view;
        fmbVar.d(document, null, this.n.get(i), null, false, false);
        fmbVar.setRecent(j94Var.n1.contains(document));
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        j94 j94Var = this.w;
        krd krdVar = j94Var.d2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new a94(context, true, krdVar, (byte) 0);
                break;
            case 1:
                frameLayout = new o94(context);
                break;
            case 2:
                dnb dnbVar = new dnb(this.c, false, false, j94Var.d2, j94Var.l2);
                dnbVar.setOnIconClickListener(new qk3(this, dnbVar, (byte) 10));
                frameLayout = dnbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                qsd.X(textView, ord.If, null);
                sw2.q(14.0f, 1, 2131749038, textView, null);
                linearLayout.addView(textView, tzg.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(an.M(17.0f), 0, an.M(17.0f), 0);
                textView2.setGravity(17);
                kl4.w(textView2, ord.Bi, null, 1, 14.0f);
                textView2.setBackground(grd.f(ord.xi, 4.0f));
                textView2.setText(qo6.M0(2131752039, null).toUpperCase());
                linearLayout.addView(textView2, tzg.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final b94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b94 b94Var = this.b;
                        switch (b) {
                            case 0:
                                j94 j94Var2 = b94Var.w;
                                k84 k84Var = j94Var2.x1;
                                if (k84Var != null) {
                                    k84Var.y(j94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                j94 j94Var3 = b94Var.w;
                                int i2 = j94Var3.g1;
                                ArrayList arrayList = q57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    kq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    b94 b94Var2 = j94Var3.C0;
                                    if (b94Var2 != null) {
                                        b94Var2.q(1, 2);
                                    }
                                    j94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = b94Var.w.c2;
                                if (eVar instanceof rx1) {
                                    ((rx1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new bp9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new bp9(-1, j94Var.f1));
                frameLayout = view;
                break;
            case 5:
                dnb dnbVar2 = new dnb(this.c, false, false, j94Var.d2, j94Var.l2);
                dnbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final b94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        b94 b94Var = this.b;
                        switch (b) {
                            case 0:
                                j94 j94Var2 = b94Var.w;
                                k84 k84Var = j94Var2.x1;
                                if (k84Var != null) {
                                    k84Var.y(j94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                j94 j94Var3 = b94Var.w;
                                int i2 = j94Var3.g1;
                                ArrayList arrayList = q57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    kq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    b94 b94Var2 = j94Var3.C0;
                                    if (b94Var2 != null) {
                                        b94Var2.q(1, 2);
                                    }
                                    j94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = b94Var.w.c2;
                                if (eVar instanceof rx1) {
                                    ((rx1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = dnbVar2;
                break;
            case 6:
                h94 h94Var = new h94(j94Var, false);
                j94Var.J0 = h94Var;
                cw cwVar = new cw(j94Var, context, h94Var);
                cwVar.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
                cwVar.setClipToPadding(false);
                cwVar.i(new rm3((byte) 2));
                cwVar.setOnItemClickListener(new t(this, (byte) 26));
                cwVar.setLayoutParams(new bp9(-1, an.M(52.0f)));
                frameLayout = cwVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = an.M(13.0f);
                int i2 = ord.yf;
                ShapeDrawable Z = ord.Z(M, ord.q1(0.12f, j94Var.x(i2)));
                msd K = qsd.K(0.12f, i2);
                linearLayout2.setBackground(Z);
                qsd.j(linearLayout2, Z, K, null, krdVar);
                m6h.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final b94 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        b94 b94Var = this.b;
                        switch (b) {
                            case 0:
                                j94 j94Var2 = b94Var.w;
                                k84 k84Var = j94Var2.x1;
                                if (k84Var != null) {
                                    k84Var.y(j94Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                j94 j94Var3 = b94Var.w;
                                int i22 = j94Var3.g1;
                                ArrayList arrayList = q57.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    kq7.w1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    b94 b94Var2 = j94Var3.C0;
                                    if (b94Var2 != null) {
                                        b94Var2.q(1, 2);
                                    }
                                    j94Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = b94Var.w.c2;
                                if (eVar instanceof rx1) {
                                    ((rx1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231905);
                qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, tzg.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                kl4.w(textView3, i2, krdVar, 1, 11.0f);
                textView3.setText(qo6.M0(2131751676, null));
                linearLayout2.addView(textView3, tzg.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, tzg.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new pp9(frameLayout);
    }
}
