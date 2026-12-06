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
public final class o44 extends be9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final w44 w;

    public o44(w44 w44Var, Context context) {
        this.w = w44Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return ef9Var.a instanceof ce9;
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
        w44 w44Var = this.w;
        ArrayList arrayList = w44Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = w44Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = ul.q.x;
                }
                this.d = measuredWidth / ul.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = w44Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return w44Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return w44Var.G1;
                    }
                    return w44Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = w44Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = w44Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = w44Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o44.G():void");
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        w44 w44Var = this.w;
        int i4 = w44Var.d1;
        int i5 = ef9Var.f;
        View view = ef9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            kbb kbbVar = (kbb) view;
                            if (yw6.d0(i4).s0) {
                                i3 = 2131750790;
                            } else {
                                i3 = 2131750791;
                            }
                            kbbVar.b(fg6.M0(i3, null), 2131232104, fg6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    hbb hbbVar = (hbb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    hbbVar.setIsLast(z);
                    return;
                }
                kbb kbbVar2 = (kbb) view;
                kbbVar2.setHeaderOnClick(null);
                if (i == w44Var.g1) {
                    if (w44Var.h1 && w44Var.i1 == null) {
                        i2 = 0;
                    } else if (w44Var.i1 != null) {
                        i2 = 2131232245;
                    } else {
                        i2 = 2131232104;
                    }
                    if (w44Var.K1 != null) {
                        chat = qh7.s1(i4).M0(Long.valueOf(w44Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    kbbVar2.a(i2, fg6.a0("CurrentGroupStickers", null, 2131751652, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        kbbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !w44Var.S2) {
                            kbbVar2.setEdit(new View.OnClickListener(this) {
                                public final o44 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    o44 o44Var = this.b;
                                    switch (b) {
                                        case 0:
                                            o44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            o44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        kbbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final o44 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                o44 o44Var = this.b;
                                switch (b) {
                                    case 0:
                                        o44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        o44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == w44Var.k1) {
                    kbbVar2.b(fg6.M0(2131746039, null), 2131232104, fg6.M0(2131752021, null), 0, 0);
                    return;
                } else if (obj == w44Var.l1) {
                    kbbVar2.a(0, fg6.M0(2131750799, null));
                    return;
                } else if (obj == w44Var.m1) {
                    kbbVar2.a(0, fg6.M0(2131746624, null));
                    return;
                } else {
                    return;
                }
            }
            b54 b54Var = (b54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    b54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = w44Var.k1;
                    } else {
                        arrayList = w44Var.l1;
                    }
                }
                if (arrayList == null) {
                    b54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    b54Var.setHeight(ul.M(8.0f));
                    return;
                } else {
                    int height = w44Var.h.getHeight() - (ul.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    b54Var.setHeight(i6);
                    return;
                }
            }
            b54Var.setHeight(ul.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        nab nabVar = (nab) view;
        nabVar.d(document, null, this.n.get(i), null, false, false);
        nabVar.setRecent(w44Var.k1.contains(document));
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        w44 w44Var = this.w;
        nvb nvbVar = w44Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new n44(context, true, nvbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new b54(context);
                break;
            case 2:
                kbb kbbVar = new kbb(this.c, false, false, w44Var.a2, w44Var.j2);
                kbbVar.setOnIconClickListener(new og3(this, kbbVar, (byte) 10));
                frameLayout = kbbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                qwb.X(textView, svb.Of, null);
                gu2.q(14.0f, 1, 2131749143, textView, null);
                linearLayout.addView(textView, n0f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(ul.M(17.0f), 0, ul.M(17.0f), 0);
                textView2.setGravity(17);
                xg4.w(textView2, svb.Hi, null, 1, 14.0f);
                textView2.setBackground(jvb.f(svb.Di, 4.0f));
                textView2.setText(fg6.M0(2131752074, null).toUpperCase());
                linearLayout.addView(textView2, n0f.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final o44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        o44 o44Var = this.b;
                        switch (b) {
                            case 0:
                                w44 w44Var2 = o44Var.w;
                                x34 x34Var = w44Var2.u1;
                                if (x34Var != null) {
                                    x34Var.y(w44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w44 w44Var3 = o44Var.w;
                                int i2 = w44Var3.d1;
                                ArrayList arrayList = yw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    qh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o44 o44Var2 = w44Var3.z0;
                                    if (o44Var2 != null) {
                                        o44Var2.q(1, 2);
                                    }
                                    w44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = o44Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new qe9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new qe9(-1, w44Var.c1));
                frameLayout = view;
                break;
            case 5:
                kbb kbbVar2 = new kbb(this.c, false, false, w44Var.a2, w44Var.j2);
                kbbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final o44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        o44 o44Var = this.b;
                        switch (b) {
                            case 0:
                                w44 w44Var2 = o44Var.w;
                                x34 x34Var = w44Var2.u1;
                                if (x34Var != null) {
                                    x34Var.y(w44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w44 w44Var3 = o44Var.w;
                                int i2 = w44Var3.d1;
                                ArrayList arrayList = yw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    qh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o44 o44Var2 = w44Var3.z0;
                                    if (o44Var2 != null) {
                                        o44Var2.q(1, 2);
                                    }
                                    w44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = o44Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = kbbVar2;
                break;
            case 6:
                u44 u44Var = new u44(w44Var, false);
                w44Var.G0 = u44Var;
                xu xuVar = new xu(w44Var, context, u44Var);
                xuVar.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), 0);
                xuVar.setClipToPadding(false);
                xuVar.i(new hs1((byte) 3));
                xuVar.setOnItemClickListener(new u(this, (byte) 25));
                xuVar.setLayoutParams(new qe9(-1, ul.M(52.0f)));
                frameLayout = xuVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = ul.M(13.0f);
                int i2 = svb.Ef;
                ShapeDrawable b0 = svb.b0(M, svb.r1(0.12f, w44Var.y(i2)));
                mwb K = qwb.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                qwb.j(linearLayout2, b0, K, null, nvbVar);
                b7f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final o44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        o44 o44Var = this.b;
                        switch (b) {
                            case 0:
                                w44 w44Var2 = o44Var.w;
                                x34 x34Var = w44Var2.u1;
                                if (x34Var != null) {
                                    x34Var.y(w44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w44 w44Var3 = o44Var.w;
                                int i22 = w44Var3.d1;
                                ArrayList arrayList = yw6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    qh7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o44 o44Var2 = w44Var3.z0;
                                    if (o44Var2 != null) {
                                        o44Var2.q(1, 2);
                                    }
                                    w44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = o44Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231899);
                qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, n0f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                xg4.w(textView3, i2, nvbVar, 1, 11.0f);
                textView3.setText(fg6.M0(2131751711, null));
                linearLayout2.addView(textView3, n0f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, n0f.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new ef9(frameLayout);
    }
}
