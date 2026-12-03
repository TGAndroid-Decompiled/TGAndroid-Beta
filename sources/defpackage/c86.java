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
public final class c86 extends lc9 {
    public final k86 c;

    public c86(k86 k86Var) {
        this.c = k86Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        k86 k86Var = this.c;
        int i = k86Var.Y1;
        if ((i != 11 && i != 34) || k86Var.P1) {
            int i2 = pd9Var.f;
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
        k86 k86Var = this.c;
        if (k86Var.c2 == i) {
            return 0;
        }
        if (k86Var.d2 == i) {
            return 2;
        }
        if (k86Var.e2 == i) {
            return 3;
        }
        if (k86Var.h2 == i) {
            return 5;
        }
        if (k86Var.i2 == i) {
            return 6;
        }
        if (k86Var.Q1 == i) {
            return 7;
        }
        if (k86Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = k86Var.l2;
        if (arrayList != null && i >= (i2 = k86Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = k86Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        k86 k86Var = this.c;
        int i2 = k86Var.Y1;
        HashSet hashSet = k86Var.p2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        wg5 wg5Var = (wg5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) k86Var.q2.get(i - k86Var.f2);
                            String str2 = (String) k86Var.r2.get(i - k86Var.f2);
                            String str3 = chat.title;
                            if (i == k86Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            wg5Var.e(chat, str3, str2, z3);
                            wg5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) k86Var.s2.get(i - k86Var.f2);
                            ArrayList arrayList = k86Var.t2;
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
                            wg5Var.S = true;
                            wg5Var.R = requirementtocontactpremium;
                            wg5Var.g();
                            if (z) {
                                d0 = qf6.M0(2131748872, null);
                            } else {
                                d0 = qf6.d0(k86Var.a, user, null, null);
                            }
                            String m = jx2.m(0, user.first_name, user.last_name);
                            if (i == k86Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            wg5Var.e(user, m, d0, z3);
                            wg5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                hj5 hj5Var = (hj5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        hj5Var.setText(qf6.M0(2131742333, null));
                        return;
                    } else {
                        hj5Var.setText(qf6.M0(2131748776, null));
                        return;
                    }
                } else if (k86Var.P1) {
                    hj5Var.setText(qf6.M0(2131752366, null));
                    return;
                } else if (k86Var.s2.size() == 1) {
                    hj5Var.setText(qf6.M0(2131752363, null));
                    return;
                } else {
                    hj5Var.setText(qf6.M0(2131752362, null));
                    return;
                }
            }
            int i4 = i - k86Var.k2;
            ArrayList arrayList2 = k86Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                f86 f86Var = (f86) view;
                e86 e86Var = (e86) k86Var.l2.get(i4);
                hp0 hp0Var = f86Var.c;
                ImageView imageView = f86Var.a;
                ura uraVar = f86Var.b;
                if (e86Var instanceof d86) {
                    f86Var.f = (d86) e86Var;
                    f86Var.e = null;
                    imageView.setVisibility(8);
                    uraVar.setVisibility(8);
                    hp0Var.setVisibility(0);
                    ura uraVar2 = f86Var.d;
                    d86 d86Var = f86Var.f;
                    if (d86Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    uraVar2.l(qf6.G(d86Var.g, str, new Object[0]), false);
                    return;
                } else if (e86Var != null) {
                    f86Var.f = null;
                    f86Var.e = e86Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(f86Var.e.a);
                    uraVar.setVisibility(0);
                    e86 e86Var2 = f86Var.e;
                    if (e86Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(f86Var.e.d);
                        sb.append("_");
                        int i5 = f86Var.e.e;
                        qf6.D0();
                        sb.append(qf6.f1(qf6.D0().A.a(i5)));
                        String N0 = qf6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = qf6.N0(f86Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(ep9.k(new StringBuilder(), f86Var.e.e, ""));
                            spannableString.setSpan(new zdc(pl.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        uraVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = qf6.M0(e86Var2.b, null);
                        if (f86Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(f86Var.e.c);
                                spannableString2.setSpan(new zdc(pl.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            uraVar.l(spannableStringBuilder2, false);
                        } else {
                            uraVar.l(M0, false);
                        }
                    }
                    hp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) k86Var.Z1.get(i - k86Var.f2);
        kb kbVar = (kb) view;
        TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
        kbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        kbVar.r.a(contains, z2);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ViewGroup kbVar;
        int i2;
        i86 i86Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        k86 k86Var = this.c;
        switch (i) {
            case 1:
                kbVar = new kb(context, new b86(this), true, 9);
                i86Var = kbVar;
                break;
            case 2:
                int i4 = wtb.a7;
                View fiaVar = new fia(context, wtb.v0(i4, k86Var.H0), 0);
                uub.h(i4, k86Var.H0, fiaVar);
                i86Var = fiaVar;
                break;
            case 3:
                View hj5Var = new hj5(context);
                hj5Var.setPadding(0, 0, 0, pl.M(8.0f));
                i86Var = hj5Var;
                break;
            case 4:
                View wg5Var = new wg5(1, 0, k86Var.H0, context, false, false);
                int i5 = k86Var.s0;
                wg5Var.setPadding(i5, 0, i5, 0);
                i86Var = wg5Var;
                break;
            case 5:
                mn4 mn4Var = new mn4(context, null);
                if (k86Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                mn4Var.setViewType(i2);
                mn4Var.setIsSingleCell(true);
                mn4Var.setIgnoreHeightCheck(true);
                mn4Var.setItemsCount(10);
                i86Var = mn4Var;
                break;
            case 6:
                i86Var = new i82(k86Var.getContext(), (byte) 11);
                break;
            case 7:
                kbVar = new FrameLayout(k86Var.getContext());
                kbVar.setPadding(pl.M(6.0f) + k86Var.s0, 0, pl.M(6.0f) + k86Var.s0, 0);
                TextView textView = new TextView(context);
                if (k86Var.H2 == null && oe2.N(k86Var.Z0())) {
                    k86Var.H2 = new sc5(this, (byte) 28);
                }
                int M = pl.M(18.0f);
                int M2 = pl.M(13.0f);
                if (k86Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, pl.M(f), pl.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                kbVar.addView(textView, sye.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = pl.M(8.0f);
                int i6 = wtb.e7;
                int v0 = wtb.v0(i6, k86Var.H0);
                int i7 = wtb.i6;
                int o = mo2.o(wtb.v0(i7, k86Var.H0), 76);
                fg0 i0 = wtb.i0(M3, M3, M3, M3, v0, o, o);
                qub M4 = uub.M(i6);
                qub g = uub.g(i7, 76);
                stb stbVar = k86Var.H0;
                textView.setBackground(i0);
                uub.j(textView, i0, M4, g, stbVar);
                uub.X(textView, wtb.G6, k86Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final c86 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        c86 c86Var = this.b;
                        switch (b) {
                            case 0:
                                k86 k86Var2 = c86Var.c;
                                bo0.y0(k86Var2.n1, k86Var2.H0, k86Var2.R1, null);
                                return;
                            case 1:
                                k86 k86Var3 = c86Var.c;
                                pl.g(k86Var3.W0());
                                k86Var3.dismiss();
                                return;
                            case 2:
                                pl.g(c86Var.c.W0());
                                return;
                            default:
                                k86 k86Var4 = c86Var.c;
                                k86Var4.H2.run();
                                k86Var4.dismiss();
                                return;
                        }
                    }
                });
                if (k86Var.H2 != null) {
                    ImageView imageView = new ImageView(k86Var.getContext());
                    imageView.setImageResource(2131232386);
                    uub.s(imageView, wtb.j5, k86Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                    int M5 = pl.M(20.0f);
                    int o2 = mo2.o(wtb.v0(i7, k86Var.H0), 76);
                    fg0 i02 = wtb.i0(M5, M5, M5, M5, 0, o2, o2);
                    qub g2 = uub.g(i7, 76);
                    stb stbVar2 = k86Var.H0;
                    imageView.setBackground(i02);
                    uub.j(imageView, i02, null, g2, stbVar2);
                    kbVar.addView(imageView, sye.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final c86 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            c86 c86Var = this.b;
                            switch (b) {
                                case 0:
                                    k86 k86Var2 = c86Var.c;
                                    bo0.y0(k86Var2.n1, k86Var2.H0, k86Var2.R1, null);
                                    return;
                                case 1:
                                    k86 k86Var3 = c86Var.c;
                                    pl.g(k86Var3.W0());
                                    k86Var3.dismiss();
                                    return;
                                case 2:
                                    pl.g(c86Var.c.W0());
                                    return;
                                default:
                                    k86 k86Var4 = c86Var.c;
                                    k86Var4.H2.run();
                                    k86Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(k86Var.W0());
                textView.setGravity(17);
                i86Var = kbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(pl.M(6.0f) + k86Var.s0, 0, pl.M(6.0f) + k86Var.s0, 0);
                linearLayout.setOrientation(1);
                ul6 ul6Var = new ul6(context);
                oa6 oa6Var = new oa6(context, null);
                if (k86Var.d1()) {
                    i3 = 2131753174;
                } else {
                    i3 = 2131753175;
                }
                SpannableStringBuilder U2 = pl.U2(qf6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new z31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = k86Var.getContext().getResources().getDrawable(2131232067).mutate();
                int i8 = wtb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                no2 no2Var = new no2(0, mutate);
                no2Var.a(i8);
                no2Var.c(pl.M(18.0f));
                no2Var.F = pl.M(11.0f);
                no2Var.r = -pl.M(5.0f);
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                oa6Var.setText(TextUtils.concat(U2, " ", pl.I2(spannableStringBuilder, spannableString, ">")));
                oa6Var.setTextSize(1, 14.0f);
                oa6Var.setLineSpacing(pl.M(3.0f), 1.0f);
                stb stbVar3 = k86Var.H0;
                if (stbVar3 instanceof x73) {
                    uub.X(oa6Var, wtb.y6, stbVar3);
                } else {
                    uub.X(oa6Var, wtb.G6, stbVar3);
                }
                oa6Var.setGravity(1);
                oa6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final c86 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        c86 c86Var = this.b;
                        switch (b) {
                            case 0:
                                k86 k86Var2 = c86Var.c;
                                bo0.y0(k86Var2.n1, k86Var2.H0, k86Var2.R1, null);
                                return;
                            case 1:
                                k86 k86Var3 = c86Var.c;
                                pl.g(k86Var3.W0());
                                k86Var3.dismiss();
                                return;
                            case 2:
                                pl.g(c86Var.c.W0());
                                return;
                            default:
                                k86 k86Var4 = c86Var.c;
                                k86Var4.H2.run();
                                k86Var4.dismiss();
                                return;
                        }
                    }
                });
                ul6Var.setOnClickListener(new oe5(oa6Var, (byte) 17));
                if (k86Var.e1()) {
                    b61 b61Var = new b61(k86Var.H0, context, true);
                    b61Var.i(qf6.M0(2131751724, null), false, true);
                    b61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final c86 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            c86 c86Var = this.b;
                            switch (b) {
                                case 0:
                                    k86 k86Var2 = c86Var.c;
                                    bo0.y0(k86Var2.n1, k86Var2.H0, k86Var2.R1, null);
                                    return;
                                case 1:
                                    k86 k86Var3 = c86Var.c;
                                    pl.g(k86Var3.W0());
                                    k86Var3.dismiss();
                                    return;
                                case 2:
                                    pl.g(c86Var.c.W0());
                                    return;
                                default:
                                    k86 k86Var4 = c86Var.c;
                                    k86Var4.H2.run();
                                    k86Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(k86Var.x2, sye.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(b61Var, sye.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, sye.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(k86Var.w2, sye.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(ul6Var, sye.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(oa6Var, sye.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                i86Var = linearLayout;
                break;
            case 9:
                i86Var = new f86(k86Var, context, k86Var.H0);
                break;
            default:
                i86 i86Var2 = new i86(k86Var, context);
                k86Var.U1 = i86Var2;
                i86Var = i86Var2;
                break;
        }
        return x07.h(i86Var, i86Var, -1, -2);
    }
}
