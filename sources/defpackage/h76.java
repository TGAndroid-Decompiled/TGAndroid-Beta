package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class h76 extends sb9 {
    public final p76 c;

    public h76(p76 p76Var) {
        this.c = p76Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        p76 p76Var = this.c;
        int i = p76Var.Y1;
        if ((i != 11 && i != 34) || p76Var.P1) {
            int i2 = yc9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.b2;
    }

    @Override
    public final int d(int i) {
        int i2;
        p76 p76Var = this.c;
        if (p76Var.c2 == i) {
            return 0;
        }
        if (p76Var.d2 == i) {
            return 2;
        }
        if (p76Var.e2 == i) {
            return 3;
        }
        if (p76Var.h2 == i) {
            return 5;
        }
        if (p76Var.i2 == i) {
            return 6;
        }
        if (p76Var.Q1 == i) {
            return 7;
        }
        if (p76Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = p76Var.l2;
        if (arrayList != null && i >= (i2 = p76Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = p76Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        p76 p76Var = this.c;
        int i2 = p76Var.Y1;
        HashSet hashSet = p76Var.p2;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        bg5 bg5Var = (bg5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) p76Var.q2.get(i - p76Var.f2);
                            String str2 = (String) p76Var.r2.get(i - p76Var.f2);
                            String str3 = chat.title;
                            if (i == p76Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            bg5Var.e(chat, str3, str2, z3);
                            bg5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) p76Var.s2.get(i - p76Var.f2);
                            ArrayList arrayList = p76Var.t2;
                            if (arrayList != null && arrayList.contains(Long.valueOf(user.id))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                requirementtocontactpremium = new TL_account.requirementToContactPremium();
                            } else {
                                requirementtocontactpremium = null;
                            }
                            bg5Var.S = true;
                            bg5Var.R = requirementtocontactpremium;
                            bg5Var.g();
                            if (z) {
                                d0 = ve6.M0(2131748872, null);
                            } else {
                                d0 = ve6.d0(p76Var.a, user, null, null);
                            }
                            String m = pw2.m(0, user.first_name, user.last_name);
                            if (i == p76Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            bg5Var.e(user, m, d0, z3);
                            bg5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                mi5 mi5Var = (mi5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        mi5Var.setText(ve6.M0(2131742341, null));
                        return;
                    } else {
                        mi5Var.setText(ve6.M0(2131748779, null));
                        return;
                    }
                } else if (p76Var.P1) {
                    mi5Var.setText(ve6.M0(2131752366, null));
                    return;
                } else if (p76Var.s2.size() == 1) {
                    mi5Var.setText(ve6.M0(2131752363, null));
                    return;
                } else {
                    mi5Var.setText(ve6.M0(2131752362, null));
                    return;
                }
            }
            int i4 = i - p76Var.k2;
            ArrayList arrayList2 = p76Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                k76 k76Var = (k76) view;
                j76 j76Var = (j76) p76Var.l2.get(i4);
                uo0 uo0Var = k76Var.c;
                ImageView imageView = k76Var.a;
                dra draVar = k76Var.b;
                if (j76Var instanceof i76) {
                    k76Var.f = (i76) j76Var;
                    k76Var.e = null;
                    imageView.setVisibility(8);
                    draVar.setVisibility(8);
                    uo0Var.setVisibility(0);
                    dra draVar2 = k76Var.d;
                    i76 i76Var = k76Var.f;
                    if (i76Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    draVar2.l(ve6.G(i76Var.g, str, new Object[0]), false);
                    return;
                } else if (j76Var != null) {
                    k76Var.f = null;
                    k76Var.e = j76Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(k76Var.e.a);
                    draVar.setVisibility(0);
                    j76 j76Var2 = k76Var.e;
                    if (j76Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(k76Var.e.d);
                        sb.append("_");
                        int i5 = k76Var.e.e;
                        ve6.D0();
                        sb.append(ve6.f1(ve6.D0().A.a(i5)));
                        String N0 = ve6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = ve6.N0(k76Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(mm9.k(new StringBuilder(), k76Var.e.e, ""));
                            spannableString.setSpan(new cdc(gl.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        draVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = ve6.M0(j76Var2.b, null);
                        if (k76Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(k76Var.e.c);
                                spannableString2.setSpan(new cdc(gl.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            draVar.l(spannableStringBuilder2, false);
                        } else {
                            draVar.l(M0, false);
                        }
                    }
                    uo0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) p76Var.Z1.get(i - p76Var.f2);
        jb jbVar = (jb) view;
        TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
        jbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        jbVar.r.a(contains, z2);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ViewGroup jbVar;
        int i2;
        n76 n76Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        p76 p76Var = this.c;
        switch (i) {
            case 1:
                jbVar = new jb(context, new g76(this), true, 9);
                n76Var = jbVar;
                break;
            case 2:
                int i4 = ctb.a7;
                View ohaVar = new oha(context, ctb.v0(i4, p76Var.H0), 0);
                aub.h(i4, p76Var.H0, ohaVar);
                n76Var = ohaVar;
                break;
            case 3:
                View mi5Var = new mi5(context);
                mi5Var.setPadding(0, 0, 0, gl.M(8.0f));
                n76Var = mi5Var;
                break;
            case 4:
                View bg5Var = new bg5(1, 0, p76Var.H0, context, false, false);
                int i5 = p76Var.s0;
                bg5Var.setPadding(i5, 0, i5, 0);
                n76Var = bg5Var;
                break;
            case 5:
                sm4 sm4Var = new sm4(context, null);
                if (p76Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                sm4Var.setViewType(i2);
                sm4Var.setIsSingleCell(true);
                sm4Var.setIgnoreHeightCheck(true);
                sm4Var.setItemsCount(10);
                n76Var = sm4Var;
                break;
            case 6:
                n76Var = new u72(p76Var.getContext(), (byte) 11);
                break;
            case 7:
                jbVar = new FrameLayout(p76Var.getContext());
                jbVar.setPadding(gl.M(6.0f) + p76Var.s0, 0, gl.M(6.0f) + p76Var.s0, 0);
                TextView textView = new TextView(context);
                if (p76Var.H2 == null && ae2.N(p76Var.Z0())) {
                    p76Var.H2 = new kc5(this, (byte) 27);
                }
                int M = gl.M(18.0f);
                int M2 = gl.M(13.0f);
                if (p76Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, gl.M(f), gl.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                jbVar.addView(textView, uxe.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = gl.M(8.0f);
                int i6 = ctb.e7;
                int v0 = ctb.v0(i6, p76Var.H0);
                int i7 = ctb.i6;
                int o = yn2.o(ctb.v0(i7, p76Var.H0), 76);
                rf0 i0 = ctb.i0(M3, M3, M3, M3, v0, o, o);
                wtb M4 = aub.M(i6);
                wtb g = aub.g(i7, 76);
                ysb ysbVar = p76Var.H0;
                textView.setBackground(i0);
                aub.j(textView, i0, M4, g, ysbVar);
                aub.X(textView, ctb.G6, p76Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final h76 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        h76 h76Var = this.b;
                        switch (b) {
                            case 0:
                                p76 p76Var2 = h76Var.c;
                                on0.y0(p76Var2.n1, p76Var2.H0, p76Var2.R1, null);
                                return;
                            case 1:
                                p76 p76Var3 = h76Var.c;
                                gl.g(p76Var3.W0());
                                p76Var3.dismiss();
                                return;
                            case 2:
                                gl.g(h76Var.c.W0());
                                return;
                            default:
                                p76 p76Var4 = h76Var.c;
                                p76Var4.H2.run();
                                p76Var4.dismiss();
                                return;
                        }
                    }
                });
                if (p76Var.H2 != null) {
                    ImageView imageView = new ImageView(p76Var.getContext());
                    imageView.setImageResource(2131232386);
                    aub.s(imageView, ctb.j5, p76Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                    int M5 = gl.M(20.0f);
                    int o2 = yn2.o(ctb.v0(i7, p76Var.H0), 76);
                    rf0 i02 = ctb.i0(M5, M5, M5, M5, 0, o2, o2);
                    wtb g2 = aub.g(i7, 76);
                    ysb ysbVar2 = p76Var.H0;
                    imageView.setBackground(i02);
                    aub.j(imageView, i02, null, g2, ysbVar2);
                    jbVar.addView(imageView, uxe.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final h76 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            h76 h76Var = this.b;
                            switch (b) {
                                case 0:
                                    p76 p76Var2 = h76Var.c;
                                    on0.y0(p76Var2.n1, p76Var2.H0, p76Var2.R1, null);
                                    return;
                                case 1:
                                    p76 p76Var3 = h76Var.c;
                                    gl.g(p76Var3.W0());
                                    p76Var3.dismiss();
                                    return;
                                case 2:
                                    gl.g(h76Var.c.W0());
                                    return;
                                default:
                                    p76 p76Var4 = h76Var.c;
                                    p76Var4.H2.run();
                                    p76Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(p76Var.W0());
                textView.setGravity(17);
                n76Var = jbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(gl.M(6.0f) + p76Var.s0, 0, gl.M(6.0f) + p76Var.s0, 0);
                linearLayout.setOrientation(1);
                zk6 zk6Var = new zk6(context);
                t96 t96Var = new t96(context, null);
                if (p76Var.d1()) {
                    i3 = 2131753174;
                } else {
                    i3 = 2131753175;
                }
                SpannableStringBuilder T2 = gl.T2(ve6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new m31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = p76Var.getContext().getResources().getDrawable(2131232067).mutate();
                int i8 = ctb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                zn2 zn2Var = new zn2(0, mutate);
                zn2Var.a(i8);
                zn2Var.c(gl.M(18.0f));
                zn2Var.F = gl.M(11.0f);
                zn2Var.r = -gl.M(5.0f);
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
                t96Var.setText(TextUtils.concat(T2, " ", gl.H2(spannableStringBuilder, spannableString, ">")));
                t96Var.setTextSize(1, 14.0f);
                t96Var.setLineSpacing(gl.M(3.0f), 1.0f);
                ysb ysbVar3 = p76Var.H0;
                if (ysbVar3 instanceof d73) {
                    aub.X(t96Var, ctb.y6, ysbVar3);
                } else {
                    aub.X(t96Var, ctb.G6, ysbVar3);
                }
                t96Var.setGravity(1);
                t96Var.setOnClickListener(new View.OnClickListener(this) {
                    public final h76 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        h76 h76Var = this.b;
                        switch (b) {
                            case 0:
                                p76 p76Var2 = h76Var.c;
                                on0.y0(p76Var2.n1, p76Var2.H0, p76Var2.R1, null);
                                return;
                            case 1:
                                p76 p76Var3 = h76Var.c;
                                gl.g(p76Var3.W0());
                                p76Var3.dismiss();
                                return;
                            case 2:
                                gl.g(h76Var.c.W0());
                                return;
                            default:
                                p76 p76Var4 = h76Var.c;
                                p76Var4.H2.run();
                                p76Var4.dismiss();
                                return;
                        }
                    }
                });
                zk6Var.setOnClickListener(new td5(t96Var, (byte) 17));
                if (p76Var.e1()) {
                    o51 o51Var = new o51(p76Var.H0, context, true);
                    o51Var.i(ve6.M0(2131751724, null), false, true);
                    o51Var.setOnClickListener(new View.OnClickListener(this) {
                        public final h76 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            h76 h76Var = this.b;
                            switch (b) {
                                case 0:
                                    p76 p76Var2 = h76Var.c;
                                    on0.y0(p76Var2.n1, p76Var2.H0, p76Var2.R1, null);
                                    return;
                                case 1:
                                    p76 p76Var3 = h76Var.c;
                                    gl.g(p76Var3.W0());
                                    p76Var3.dismiss();
                                    return;
                                case 2:
                                    gl.g(h76Var.c.W0());
                                    return;
                                default:
                                    p76 p76Var4 = h76Var.c;
                                    p76Var4.H2.run();
                                    p76Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(p76Var.x2, uxe.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o51Var, uxe.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, uxe.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(p76Var.w2, uxe.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(zk6Var, uxe.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(t96Var, uxe.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                n76Var = linearLayout;
                break;
            case 9:
                n76Var = new k76(p76Var, context, p76Var.H0);
                break;
            default:
                n76 n76Var2 = new n76(p76Var, context);
                p76Var.U1 = n76Var2;
                n76Var = n76Var2;
                break;
        }
        return sw6.h(n76Var, n76Var, -1, -2);
    }
}
