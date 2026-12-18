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
public final class ag6 extends an9 {
    public final ig6 c;

    public ag6(ig6 ig6Var) {
        this.c = ig6Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        ig6 ig6Var = this.c;
        int i = ig6Var.b2;
        if ((i != 11 && i != 34) || ig6Var.S1) {
            int i2 = co9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.e2;
    }

    @Override
    public final int d(int i) {
        int i2;
        ig6 ig6Var = this.c;
        if (ig6Var.f2 == i) {
            return 0;
        }
        if (ig6Var.g2 == i) {
            return 2;
        }
        if (ig6Var.h2 == i) {
            return 3;
        }
        if (ig6Var.k2 == i) {
            return 5;
        }
        if (ig6Var.l2 == i) {
            return 6;
        }
        if (ig6Var.T1 == i) {
            return 7;
        }
        if (ig6Var.m2 == i) {
            return 8;
        }
        ArrayList arrayList = ig6Var.o2;
        if (arrayList != null && i >= (i2 = ig6Var.n2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = ig6Var.b2;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        ig6 ig6Var = this.c;
        int i2 = ig6Var.b2;
        HashSet hashSet = ig6Var.s2;
        int i3 = co9Var.f;
        View view = co9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        fo5 fo5Var = (fo5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) ig6Var.t2.get(i - ig6Var.i2);
                            String str2 = (String) ig6Var.u2.get(i - ig6Var.i2);
                            String str3 = chat.title;
                            if (i == ig6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            fo5Var.e(chat, str3, str2, z3);
                            fo5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) ig6Var.v2.get(i - ig6Var.i2);
                            ArrayList arrayList = ig6Var.w2;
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
                            fo5Var.V = true;
                            fo5Var.U = requirementtocontactpremium;
                            fo5Var.g();
                            if (z) {
                                d0 = on6.M0(2131748811, null);
                            } else {
                                d0 = on6.d0(ig6Var.a, user, null, null);
                            }
                            String m = gz2.m(0, user.first_name, user.last_name);
                            if (i == ig6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            fo5Var.e(user, m, d0, z3);
                            fo5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                qq5 qq5Var = (qq5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        qq5Var.setText(on6.M0(2131742210, null));
                        return;
                    } else {
                        qq5Var.setText(on6.M0(2131748715, null));
                        return;
                    }
                } else if (ig6Var.S1) {
                    qq5Var.setText(on6.M0(2131752368, null));
                    return;
                } else if (ig6Var.v2.size() == 1) {
                    qq5Var.setText(on6.M0(2131752365, null));
                    return;
                } else {
                    qq5Var.setText(on6.M0(2131752364, null));
                    return;
                }
            }
            int i4 = i - ig6Var.n2;
            ArrayList arrayList2 = ig6Var.o2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                dg6 dg6Var = (dg6) view;
                cg6 cg6Var = (cg6) ig6Var.o2.get(i4);
                iq0 iq0Var = dg6Var.c;
                ImageView imageView = dg6Var.a;
                t3b t3bVar = dg6Var.b;
                if (cg6Var instanceof bg6) {
                    dg6Var.f = (bg6) cg6Var;
                    dg6Var.e = null;
                    imageView.setVisibility(8);
                    t3bVar.setVisibility(8);
                    iq0Var.setVisibility(0);
                    t3b t3bVar2 = dg6Var.d;
                    bg6 bg6Var = dg6Var.f;
                    if (bg6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    t3bVar2.l(on6.G(bg6Var.g, str, new Object[0]), false);
                    return;
                } else if (cg6Var != null) {
                    dg6Var.f = null;
                    dg6Var.e = cg6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(dg6Var.e.a);
                    t3bVar.setVisibility(0);
                    cg6 cg6Var2 = dg6Var.e;
                    if (cg6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(dg6Var.e.d);
                        sb.append("_");
                        int i5 = dg6Var.e.e;
                        on6.D0();
                        sb.append(on6.f1(on6.D0().A.a(i5)));
                        String N0 = on6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = on6.N0(dg6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(cyb.h(new StringBuilder(), dg6Var.e.e, ""));
                            spannableString.setSpan(new wqc(cm.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        t3bVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = on6.M0(cg6Var2.b, null);
                        if (dg6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(dg6Var.e.c);
                                spannableString2.setSpan(new wqc(cm.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            t3bVar.l(spannableStringBuilder2, false);
                        } else {
                            t3bVar.l(M0, false);
                        }
                    }
                    iq0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) ig6Var.c2.get(i - ig6Var.i2);
        nb nbVar = (nb) view;
        TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
        nbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        nbVar.r.a(contains, z2);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        gg6 gg6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        ig6 ig6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new zf6(this), true, 9);
                gg6Var = nbVar;
                break;
            case 2:
                int i4 = j6c.U6;
                View auaVar = new aua(context, j6c.u0(i4, ig6Var.K0), 0);
                m7c.h(i4, ig6Var.K0, auaVar);
                gg6Var = auaVar;
                break;
            case 3:
                View qq5Var = new qq5(context);
                qq5Var.setPadding(0, 0, 0, cm.M(8.0f));
                gg6Var = qq5Var;
                break;
            case 4:
                View fo5Var = new fo5(1, 0, ig6Var.K0, context, false, false);
                int i5 = ig6Var.v0;
                fo5Var.setPadding(i5, 0, i5, 0);
                gg6Var = fo5Var;
                break;
            case 5:
                js4 js4Var = new js4(context, null);
                if (ig6Var.b2 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                js4Var.setViewType(i2);
                js4Var.setIsSingleCell(true);
                js4Var.setIgnoreHeightCheck(true);
                js4Var.setItemsCount(10);
                gg6Var = js4Var;
                break;
            case 6:
                gg6Var = new q92(ig6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(ig6Var.getContext());
                nbVar.setPadding(cm.M(6.0f) + ig6Var.v0, 0, cm.M(6.0f) + ig6Var.v0, 0);
                TextView textView = new TextView(context);
                if (ig6Var.K2 == null && dg2.N(ig6Var.Z0())) {
                    ig6Var.K2 = new nd6(this, (byte) 2);
                }
                int M = cm.M(18.0f);
                int M2 = cm.M(13.0f);
                if (ig6Var.K2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, cm.M(f), cm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, zdf.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = cm.M(8.0f);
                int i6 = j6c.Y6;
                int u0 = j6c.u0(i6, ig6Var.K0);
                int i7 = j6c.c6;
                int o = lq2.o(j6c.u0(i7, ig6Var.K0), 76);
                w2a g0 = j6c.g0(M3, M3, M3, M3, u0, o, o);
                i7c M4 = m7c.M(i6);
                i7c g = m7c.g(i7, 76);
                f6c f6cVar = ig6Var.K0;
                textView.setBackground(g0);
                m7c.j(textView, g0, M4, g, f6cVar);
                m7c.X(textView, j6c.A6, ig6Var.K0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final ag6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ag6 ag6Var = this.b;
                        switch (b) {
                            case 0:
                                ig6 ig6Var2 = ag6Var.c;
                                cp0.x0(ig6Var2.q1, ig6Var2.K0, ig6Var2.U1, null);
                                return;
                            case 1:
                                ig6 ig6Var3 = ag6Var.c;
                                cm.g(ig6Var3.W0());
                                ig6Var3.dismiss();
                                return;
                            case 2:
                                cm.g(ag6Var.c.W0());
                                return;
                            default:
                                ig6 ig6Var4 = ag6Var.c;
                                ig6Var4.K2.run();
                                ig6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (ig6Var.K2 != null) {
                    ImageView imageView = new ImageView(ig6Var.getContext());
                    imageView.setImageResource(2131232392);
                    m7c.s(imageView, j6c.d5, ig6Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                    int M5 = cm.M(20.0f);
                    int o2 = lq2.o(j6c.u0(i7, ig6Var.K0), 76);
                    w2a g02 = j6c.g0(M5, M5, M5, M5, 0, o2, o2);
                    i7c g2 = m7c.g(i7, 76);
                    f6c f6cVar2 = ig6Var.K0;
                    imageView.setBackground(g02);
                    m7c.j(imageView, g02, null, g2, f6cVar2);
                    nbVar.addView(imageView, zdf.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final ag6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ag6 ag6Var = this.b;
                            switch (b) {
                                case 0:
                                    ig6 ig6Var2 = ag6Var.c;
                                    cp0.x0(ig6Var2.q1, ig6Var2.K0, ig6Var2.U1, null);
                                    return;
                                case 1:
                                    ig6 ig6Var3 = ag6Var.c;
                                    cm.g(ig6Var3.W0());
                                    ig6Var3.dismiss();
                                    return;
                                case 2:
                                    cm.g(ag6Var.c.W0());
                                    return;
                                default:
                                    ig6 ig6Var4 = ag6Var.c;
                                    ig6Var4.K2.run();
                                    ig6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(ig6Var.W0());
                textView.setGravity(17);
                gg6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(cm.M(6.0f) + ig6Var.v0, 0, cm.M(6.0f) + ig6Var.v0, 0);
                linearLayout.setOrientation(1);
                vt6 vt6Var = new vt6(context);
                mi6 mi6Var = new mi6(context, null);
                if (ig6Var.d1()) {
                    i3 = 2131753176;
                } else {
                    i3 = 2131753177;
                }
                SpannableStringBuilder V2 = cm.V2(on6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new a51(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = ig6Var.getContext().getResources().getDrawable(2131232073).mutate();
                int i8 = j6c.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                mq2 mq2Var = new mq2(0, mutate);
                mq2Var.a(i8);
                mq2Var.c(cm.M(18.0f));
                mq2Var.I = cm.M(11.0f);
                mq2Var.r = -cm.M(5.0f);
                spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
                mi6Var.setText(TextUtils.concat(V2, " ", cm.J2(spannableStringBuilder, spannableString, ">")));
                mi6Var.setTextSize(1, 14.0f);
                mi6Var.setLineSpacing(cm.M(3.0f), 1.0f);
                f6c f6cVar3 = ig6Var.K0;
                if (f6cVar3 instanceof y93) {
                    m7c.X(mi6Var, j6c.s6, f6cVar3);
                } else {
                    m7c.X(mi6Var, j6c.A6, f6cVar3);
                }
                mi6Var.setGravity(1);
                mi6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ag6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ag6 ag6Var = this.b;
                        switch (b) {
                            case 0:
                                ig6 ig6Var2 = ag6Var.c;
                                cp0.x0(ig6Var2.q1, ig6Var2.K0, ig6Var2.U1, null);
                                return;
                            case 1:
                                ig6 ig6Var3 = ag6Var.c;
                                cm.g(ig6Var3.W0());
                                ig6Var3.dismiss();
                                return;
                            case 2:
                                cm.g(ag6Var.c.W0());
                                return;
                            default:
                                ig6 ig6Var4 = ag6Var.c;
                                ig6Var4.K2.run();
                                ig6Var4.dismiss();
                                return;
                        }
                    }
                });
                vt6Var.setOnClickListener(new ck5(mi6Var, (byte) 21));
                if (ig6Var.e1()) {
                    f71 f71Var = new f71(ig6Var.K0, context, true);
                    f71Var.i(on6.M0(2131751726, null), false, true);
                    f71Var.setOnClickListener(new View.OnClickListener(this) {
                        public final ag6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ag6 ag6Var = this.b;
                            switch (b) {
                                case 0:
                                    ig6 ig6Var2 = ag6Var.c;
                                    cp0.x0(ig6Var2.q1, ig6Var2.K0, ig6Var2.U1, null);
                                    return;
                                case 1:
                                    ig6 ig6Var3 = ag6Var.c;
                                    cm.g(ig6Var3.W0());
                                    ig6Var3.dismiss();
                                    return;
                                case 2:
                                    cm.g(ag6Var.c.W0());
                                    return;
                                default:
                                    ig6 ig6Var4 = ag6Var.c;
                                    ig6Var4.K2.run();
                                    ig6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(ig6Var.A2, zdf.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(f71Var, zdf.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, zdf.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(ig6Var.z2, zdf.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(vt6Var, zdf.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(mi6Var, zdf.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                gg6Var = linearLayout;
                break;
            case 9:
                gg6Var = new dg6(ig6Var, context, ig6Var.K0);
                break;
            default:
                gg6 gg6Var2 = new gg6(ig6Var, context);
                ig6Var.X1 = gg6Var2;
                gg6Var = gg6Var2;
                break;
        }
        return ny6.g(gg6Var, gg6Var, -1, -2);
    }
}
