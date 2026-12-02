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
public final class j44 extends lc9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final r44 w;

    public j44(r44 r44Var, Context context) {
        this.w = r44Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return pd9Var.a instanceof mc9;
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
        r44 r44Var = this.w;
        ArrayList arrayList = r44Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = r44Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = ol.q.x;
                }
                this.d = measuredWidth / ol.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = r44Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return r44Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return r44Var.G1;
                    }
                    return r44Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = r44Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = r44Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = r44Var.G1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j44.G():void");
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        r44 r44Var = this.w;
        int i4 = r44Var.d1;
        int i5 = pd9Var.f;
        View view = pd9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            o9b o9bVar = (o9b) view;
                            if (hw6.d0(i4).s0) {
                                i3 = 2131750789;
                            } else {
                                i3 = 2131750790;
                            }
                            o9bVar.b(pf6.M0(i3, null), 2131232104, pf6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    l9b l9bVar = (l9b) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    l9bVar.setIsLast(z);
                    return;
                }
                o9b o9bVar2 = (o9b) view;
                o9bVar2.setHeaderOnClick(null);
                if (i == r44Var.g1) {
                    if (r44Var.h1 && r44Var.i1 == null) {
                        i2 = 0;
                    } else if (r44Var.i1 != null) {
                        i2 = 2131232245;
                    } else {
                        i2 = 2131232104;
                    }
                    if (r44Var.K1 != null) {
                        chat = zg7.s1(i4).M0(Long.valueOf(r44Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    o9bVar2.a(i2, pf6.a0("CurrentGroupStickers", null, 2131751651, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        o9bVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !r44Var.S2) {
                            o9bVar2.setEdit(new View.OnClickListener(this) {
                                public final j44 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    j44 j44Var = this.b;
                                    switch (b) {
                                        case 0:
                                            j44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            j44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        o9bVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final j44 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                j44 j44Var = this.b;
                                switch (b) {
                                    case 0:
                                        j44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        j44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == r44Var.k1) {
                    o9bVar2.b(pf6.M0(2131746078, null), 2131232104, pf6.M0(2131752020, null), 0, 0);
                    return;
                } else if (obj == r44Var.l1) {
                    o9bVar2.a(0, pf6.M0(2131750798, null));
                    return;
                } else if (obj == r44Var.m1) {
                    o9bVar2.a(0, pf6.M0(2131746663, null));
                    return;
                } else {
                    return;
                }
            }
            w44 w44Var = (w44) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    w44Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = r44Var.k1;
                    } else {
                        arrayList = r44Var.l1;
                    }
                }
                if (arrayList == null) {
                    w44Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    w44Var.setHeight(ol.M(8.0f));
                    return;
                } else {
                    int height = r44Var.h.getHeight() - (ol.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    w44Var.setHeight(i6);
                    return;
                }
            }
            w44Var.setHeight(ol.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        r8b r8bVar = (r8b) view;
        r8bVar.d(document, null, this.n.get(i), null, false, false);
        r8bVar.setRecent(r44Var.k1.contains(document));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        r44 r44Var = this.w;
        stb stbVar = r44Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new i44(context, true, stbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new w44(context);
                break;
            case 2:
                o9b o9bVar = new o9b(this.c, false, false, r44Var.a2, r44Var.j2);
                o9bVar.setOnIconClickListener(new ig3(this, o9bVar, (byte) 10));
                frameLayout = o9bVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                vub.X(textView, xtb.Of, null);
                wt2.r(14.0f, 1, 2131749142, textView, null);
                linearLayout.addView(textView, tye.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(ol.M(17.0f), 0, ol.M(17.0f), 0);
                textView2.setGravity(17);
                jg4.w(textView2, xtb.Ji, null, 1, 14.0f);
                textView2.setBackground(otb.f(xtb.Fi, 4.0f));
                textView2.setText(pf6.M0(2131752073, null).toUpperCase());
                linearLayout.addView(textView2, tye.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final j44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        j44 j44Var = this.b;
                        switch (b) {
                            case 0:
                                r44 r44Var2 = j44Var.w;
                                s34 s34Var = r44Var2.u1;
                                if (s34Var != null) {
                                    s34Var.y(r44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                r44 r44Var3 = j44Var.w;
                                int i2 = r44Var3.d1;
                                ArrayList arrayList = hw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    zg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    j44 j44Var2 = r44Var3.z0;
                                    if (j44Var2 != null) {
                                        j44Var2.q(1, 2);
                                    }
                                    r44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = j44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new bd9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new bd9(-1, r44Var.c1));
                frameLayout = view;
                break;
            case 5:
                o9b o9bVar2 = new o9b(this.c, false, false, r44Var.a2, r44Var.j2);
                o9bVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final j44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        j44 j44Var = this.b;
                        switch (b) {
                            case 0:
                                r44 r44Var2 = j44Var.w;
                                s34 s34Var = r44Var2.u1;
                                if (s34Var != null) {
                                    s34Var.y(r44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                r44 r44Var3 = j44Var.w;
                                int i2 = r44Var3.d1;
                                ArrayList arrayList = hw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    zg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    j44 j44Var2 = r44Var3.z0;
                                    if (j44Var2 != null) {
                                        j44Var2.q(1, 2);
                                    }
                                    r44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = j44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = o9bVar2;
                break;
            case 6:
                p44 p44Var = new p44(r44Var, false);
                r44Var.G0 = p44Var;
                ru ruVar = new ru(r44Var, context, p44Var);
                ruVar.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
                ruVar.setClipToPadding(false);
                ruVar.i(new bs1((byte) 3));
                ruVar.setOnItemClickListener(new u(this, (byte) 25));
                ruVar.setLayoutParams(new bd9(-1, ol.M(52.0f)));
                frameLayout = ruVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = ol.M(13.0f);
                int i2 = xtb.Ef;
                ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.12f, r44Var.x(i2)));
                rub K = vub.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                vub.j(linearLayout2, b0, K, null, stbVar);
                e5f.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final j44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        j44 j44Var = this.b;
                        switch (b) {
                            case 0:
                                r44 r44Var2 = j44Var.w;
                                s34 s34Var = r44Var2.u1;
                                if (s34Var != null) {
                                    s34Var.y(r44Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                r44 r44Var3 = j44Var.w;
                                int i22 = r44Var3.d1;
                                ArrayList arrayList = hw6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    zg7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    j44 j44Var2 = r44Var3.z0;
                                    if (j44Var2 != null) {
                                        j44Var2.q(1, 2);
                                    }
                                    r44Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = j44Var.w.Z1;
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
                vub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, tye.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                jg4.w(textView3, i2, stbVar, 1, 11.0f);
                textView3.setText(pf6.M0(2131751710, null));
                linearLayout2.addView(textView3, tye.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, tye.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new pd9(frameLayout);
    }
}
