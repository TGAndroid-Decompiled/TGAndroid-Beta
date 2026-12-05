package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.SessionsActivity;
public final class o39 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public o39(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        ghd ghdVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        pab j;
        ghd ghdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        iya iyaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                t39 t39Var = (t39) this.b;
                y54 y54Var = (y54) this.c;
                if (t39Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, t39Var.getValue());
                    gh6 gh6Var = (gh6) y54Var.b;
                    TLRPC.User user = (TLRPC.User) y54Var.c;
                    if (gh6Var.getLocationController().h(gh6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gh6Var.getParentActivity());
                        alertDialog$Builder.a.S = ag6.M0(2131745125, null);
                        alertDialog$Builder.a.U = ag6.M0(2131745126, null);
                        alertDialog$Builder.j(ag6.M0(2131745127, null), new kf(gh6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        gh6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        gh6Var.O.M = true;
                        gh6Var.c.setImageResource(2131232219);
                        gh6Var.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        gh6Var.getLocationController().o(max, gh6Var.m0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        t39Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                h49 h49Var = (h49) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = h49Var.a[0].getText().toString();
                String obj2 = h49Var.a[3].getText().toString();
                String obj3 = h49Var.a[2].getText().toString();
                String obj4 = h49Var.a[1].getText().toString();
                String obj5 = h49Var.a[4].getText().toString();
                try {
                    if (h49Var.w == 3) {
                        va6 a = b49.a();
                        a.o(h49Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        h49Var.b0(context, a.c().e());
                        return;
                    }
                    if (!TextUtils.isEmpty(obj)) {
                        sb.append("server=");
                        sb.append(URLEncoder.encode(obj, "UTF-8"));
                    }
                    if (!TextUtils.isEmpty(obj4)) {
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("port=");
                        sb.append(URLEncoder.encode(obj4, "UTF-8"));
                    }
                    if (h49Var.w == 2) {
                        str = "https://t.me/proxy?";
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("secret=");
                        sb.append(URLEncoder.encode(obj5, "UTF-8"));
                    } else {
                        str = "https://t.me/socks?";
                        if (!TextUtils.isEmpty(obj3)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("user=");
                            sb.append(URLEncoder.encode(obj3, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj2)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("pass=");
                            sb.append(URLEncoder.encode(obj2, "UTF-8"));
                        }
                    }
                    if (sb.length() != 0) {
                        h49Var.b0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                d59 d59Var = (d59) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = pl.C0(d59Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        pl.X(context2).startActivityForResult(Intent.createChooser(intent, d59Var.k0.getText()), 500);
                        return;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 3:
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) this.b);
                Intent createChooser = Intent.createChooser(intent2, ag6.M0(2131745130, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 4:
                ac9 ac9Var = (ac9) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = ac9Var.O1;
                if (!arrayList.isEmpty()) {
                    b55 b55Var = ac9Var.R1;
                    if (!b55Var.R) {
                        b55Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(uh3.n(tL_myBoost.peer)));
                        }
                        mo0.a(chat.id, arrayList2, new jv0(ac9Var, chat, arrayList2, hashSet, (byte) 18), new wm7(ac9Var, (byte) 26));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((ek9) this.b).g0((hj9) this.c);
                return;
            case 6:
                dk9 dk9Var = (dk9) this.b;
                ck9 ck9Var = (ck9) this.c;
                ny5 I = ny5.I(dk9Var.c, dk9Var.H0, dk9Var.R1);
                I.b(2131231897, ag6.M0(2131745810, null), new zj9(ck9Var, (byte) 3), false);
                I.b(2131231895, ag6.M0(2131745814, null), new zj9(ck9Var, (byte) 4), false);
                I.b(2131231896, ag6.M0(2131745812, null), new zj9(ck9Var, (byte) 5), false);
                I.t = false;
                I.p0 = true;
                I.d0(0.0f, pl.M(-8.0f));
                I.c0();
                return;
            case 7:
                ((nn9) this.b).k0((Context) this.c, view);
                return;
            case 8:
                v6a v6aVar = (v6a) this.b;
                Context context3 = (Context) this.c;
                if (v6aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    q3a q3aVar = new q3a(v6aVar, zArr, (byte) 2);
                    Pattern pattern = rj.a;
                    if (context3 != null) {
                        int w0 = lvb.w0(null, lvb.j5, false);
                        int w02 = lvb.w0(null, lvb.h5, false);
                        lvb.w0(null, lvb.Aj, false);
                        lvb.w0(null, lvb.Ej, false);
                        lvb.w0(null, lvb.E8, false);
                        lvb.w0(null, lvb.G8, false);
                        lvb.w0(null, lvb.i6, false);
                        int w03 = lvb.w0(null, lvb.Ji, false);
                        int w04 = lvb.w0(null, lvb.Fi, false);
                        int w05 = lvb.w0(null, lvb.Hi, false);
                        ghd ghdVar3 = new ghd(context3, null);
                        ((ly0) ghdVar3.a).u0 = false;
                        pw7 pw7Var = new pw7(context3, null);
                        pw7Var.setTextColor(w0);
                        pw7Var.setTextOffset(pl.M(10.0f));
                        pw7Var.setItemCount(5);
                        pw7 pw7Var2 = new pw7(context3, null);
                        pw7Var2.setItemCount(5);
                        pw7Var2.setTextColor(w0);
                        pw7Var2.setTextOffset(-pl.M(10.0f));
                        pw7 pw7Var3 = new pw7(context3, null);
                        pw7Var3.setItemCount(5);
                        pw7Var3.setTextColor(w0);
                        pw7Var3.setTextOffset(-pl.M(34.0f));
                        ii iiVar = new ii(context3, pw7Var, pw7Var2, pw7Var3, (byte) 4);
                        iiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        iiVar.addView(frameLayout, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(ag6.M0(2131745198, null));
                        textView.setTextColor(w0);
                        zt2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new q8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        iiVar.addView(linearLayout, j0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        xb xbVar = new xb(context3, (byte) 4);
                        linearLayout.addView(pw7Var, j0f.l(0.5f, 0, 270));
                        pw7Var.setMinValue(0);
                        pw7Var.setMaxValue(365);
                        pw7Var.setWrapSelectorWheel(false);
                        pw7Var.setFormatter(new jg((byte) 4));
                        qe qeVar = new qe(pw7Var, pw7Var2, pw7Var3, (byte) 2);
                        pw7Var.setOnValueChangedListener(qeVar);
                        pw7Var2.setMinValue(0);
                        pw7Var2.setMaxValue(23);
                        linearLayout.addView(pw7Var2, j0f.l(0.2f, 0, 270));
                        pw7Var2.setFormatter(new jg((byte) 5));
                        pw7Var2.setOnValueChangedListener(qeVar);
                        pw7Var3.setMinValue(0);
                        pw7Var3.setMaxValue(59);
                        pw7Var3.setValue(0);
                        pw7Var3.setFormatter(new jg((byte) 6));
                        linearLayout.addView(pw7Var3, j0f.l(0.3f, 0, 270));
                        pw7Var3.setOnValueChangedListener(qeVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            long j2 = currentTimeMillis * 1000;
                            ghdVar = ghdVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                pw7Var3.setValue(calendar.get(12));
                                pw7Var2.setValue(calendar.get(11));
                                pw7Var.setValue(timeInMillis);
                            }
                        } else {
                            ghdVar = ghdVar3;
                        }
                        rj.g(null, null, 0L, 0L, 0, pw7Var, pw7Var2, pw7Var3);
                        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                        xbVar.setGravity(17);
                        xbVar.setTextColor(w03);
                        xbVar.setTextSize(1, 14.0f);
                        xbVar.setTypeface(pl.o());
                        int M = pl.M(8.0f);
                        xbVar.setBackgroundDrawable(lvb.i0(M, M, M, M, w04, w05, w05));
                        xbVar.setText(ag6.M0(2131745200, null));
                        iiVar.addView(xbVar, j0f.t(-1, 48, 83, 16, 15, 16, 16));
                        ghd ghdVar4 = ghdVar;
                        ghdVar2 = ghdVar4;
                        xbVar.setOnClickListener(new fg(pw7Var, pw7Var2, pw7Var3, calendar, q3aVar, ghdVar4, (byte) 1));
                        ly0 ly0Var = (ly0) ghdVar2.a;
                        ly0Var.N = iiVar;
                        ly0Var.show();
                        ly0Var.o0(w02);
                        ly0Var.G(w02);
                    }
                    pf pfVar = new pf(v6aVar, zArr, (byte) 14);
                    ly0 ly0Var2 = (ly0) ghdVar2.a;
                    ly0Var2.G0 = pfVar;
                    ly0Var2.show();
                    v6aVar.x = ly0Var2;
                    v6aVar.a(false);
                    return;
                }
                return;
            case 9:
                z8a z8aVar = (z8a) this.b;
                h71 h71Var = (h71) this.c;
                HashSet hashSet2 = z8aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = z8aVar.P1.l;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj7 = arrayList4.get(i3);
                                i3++;
                                savedStarGift = (TL_stars.SavedStarGift) obj7;
                                int i4 = savedStarGift.msg_id;
                                if (i4 != 0) {
                                    if (i4 == longValue) {
                                    }
                                }
                                if (savedStarGift.saved_id == longValue) {
                                }
                            } else {
                                savedStarGift = null;
                            }
                        }
                        if (savedStarGift != null) {
                            arrayList3.add(savedStarGift);
                        }
                    }
                    h71Var.a(arrayList3);
                    z8aVar.dismiss();
                    return;
                }
                return;
            case 10:
                f4b f4bVar = ((y8a) this.b).c.P1;
                f4bVar.e = !f4bVar.e;
                ((x8a) this.c).run();
                f4bVar.k(true);
                return;
            case 11:
                c9a c9aVar = (c9a) this.b;
                pr7 pr7Var = (pr7) this.c;
                if (c9aVar.Q1.g() != 0) {
                    pr7Var.a(new ArrayList(c9aVar.R1.values()));
                    c9aVar.dismiss();
                    return;
                }
                return;
            case 12:
                aba abaVar = (aba) this.b;
                xx9 xx9Var = (xx9) this.c;
                b61 b61Var = abaVar.l1;
                if (b61Var.e0 && !b61Var.R) {
                    pl.v1(abaVar.i1);
                    b61Var.setLoading(true);
                    xx9Var.a(abaVar.u1);
                    return;
                }
                return;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
                Integer num = (Integer) view.getTag();
                if (num.intValue() == 0) {
                    i = 7;
                } else if (num.intValue() == 1) {
                    i = 90;
                } else if (num.intValue() == 2) {
                    i = 183;
                } else if (num.intValue() == 3) {
                    i = 365;
                } else {
                    i = 0;
                }
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i;
                sessionsActivity.s = i;
                rha rhaVar = sessionsActivity.a;
                if (rhaVar != null) {
                    rhaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new ng2((byte) 0));
                return;
            case 14:
                nsa nsaVar = (nsa) this.b;
                r7 r7Var = (r7) this.c;
                if (r7Var.getFilter().h) {
                    if (!r7Var.a.f) {
                        r7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        nsaVar.W(r7Var.getFilter());
                        return;
                    }
                }
                return;
            case 15:
                bwa bwaVar = (bwa) this.b;
                awa awaVar = (awa) this.c;
                String str2 = awaVar.a;
                if (!awaVar.b0) {
                    if (!awaVar.d0) {
                        if (awaVar.c0) {
                            DictationAsr.R(str2);
                            if (DictationAsr.A()) {
                                DictationAsr.m0(str2);
                            } else {
                                DictationAsr.o0(str2, true);
                            }
                        } else {
                            DictationAsr.u(awaVar.h, str2);
                        }
                    }
                } else if (DictationAsr.A()) {
                    DictationAsr.m0(str2);
                } else {
                    DictationAsr.o0(str2, !DictationAsr.E(str2));
                }
                awaVar.e();
                bwaVar.i0();
                return;
            case 16:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(t6b.K0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 17:
                mya myaVar = (mya) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                gya gyaVar = myaVar.f2;
                int i5 = myaVar.q2;
                if (i5 == 2) {
                    gyaVar.setPreviewingAttributes(arrayList5);
                    myaVar.W0(1);
                    return;
                } else if (i5 == 1) {
                    iya iyaVar2 = new iya(gyaVar.getUpgradeBackdropAttribute(), gyaVar.getUpgradePatternAttribute(), gyaVar.getUpgradeImageViewAttribute());
                    myaVar.k2 = iyaVar2;
                    gyaVar.setPreviewAttributes(iyaVar2);
                    myaVar.W0(2);
                    return;
                } else {
                    return;
                }
            case 18:
                iya iyaVar3 = (iya) this.c;
                mya myaVar2 = ((hya) this.b).Q;
                int i6 = myaVar2.q2;
                gya gyaVar2 = myaVar2.f2;
                if (i6 == 1) {
                    myaVar2.k2 = new iya(gyaVar2.getUpgradeBackdropAttribute(), gyaVar2.getUpgradePatternAttribute(), gyaVar2.getUpgradeImageViewAttribute());
                    myaVar2.W0(2);
                }
                int i7 = myaVar2.a2.s;
                iya iyaVar4 = myaVar2.k2;
                if (iyaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = iyaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = iyaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = iyaVar4.b;
                    if (i7 == 1) {
                        iyaVar = new iya(iyaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        iyaVar = new iya(stargiftattributebackdrop, iyaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        iyaVar = new iya(stargiftattributebackdrop, stargiftattributepattern, iyaVar3.c);
                    }
                }
                myaVar2.k2 = iyaVar;
                gyaVar2.setPreviewAttributes(iyaVar);
                myaVar2.Y0();
                return;
            case 19:
                d2b d2bVar = (d2b) this.b;
                boolean z2 = !d2bVar.r3;
                d2bVar.r3 = z2;
                ((ii2) this.c).c(z2, true);
                return;
            case 20:
                l11.w(((d2b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 21:
                ((d2b) this.b).o2((CharSequence) this.c);
                return;
            case 22:
                c1b c1bVar = (c1b) this.b;
                hvb hvbVar = (hvb) this.c;
                if (c1bVar.F.getAlpha() >= 1.0f && !c1bVar.i0 && !c1bVar.k0 && c1bVar.e0 != null) {
                    new mya(c1bVar.getContext(), hvbVar, c1bVar.a0, c1bVar.d0, c1bVar.e0, true).show();
                    return;
                }
                return;
            case 23:
                l11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                c9b c9bVar = ((h8b) this.b).e0;
                c9bVar.getOrCreateStoryViewer().G(c9bVar.getParentActivity(), ((z8b) this.c).b(), c9bVar.D0, udb.a(c9bVar.T));
                return;
            case 25:
                l8b l8bVar = (l8b) this.b;
                x86 x86Var = (x86) this.c;
                int i8 = l8bVar.c;
                m8b m8bVar = l8bVar.d;
                un4 un4Var = l8bVar.a;
                if (un4Var.c) {
                    ArrayList arrayList6 = m8bVar.n;
                    ng0 ng0Var = m8bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((l8b) arrayList6.get(i9)).a.c || !((l8b) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    m8bVar.f();
                    if (z) {
                        pl.B3(un4Var);
                        return;
                    }
                    un4Var.setChecked(!un4Var.b);
                    x86Var.n = un4Var.b;
                    m8bVar.b.z();
                    if (m8bVar.r.c > 0 && i8 < ng0Var.d.size()) {
                        ((x86) ng0Var.d.get(i8)).n = un4Var.b;
                        ng0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                sab sabVar = (sab) this.b;
                o62 o62Var = (o62) this.c;
                pab[] pabVarArr = sabVar.I;
                if (pabVarArr != null && pabVarArr.length != 0 && sabVar.J != null && (j = sabVar.j(sabVar.o0, sabVar.p0)) != null) {
                    o62Var.a(j);
                    return;
                }
                return;
            case 27:
                oy2.e().l(((vbb) this.b).r.c2);
                oy2.e().n((eab) this.c);
                return;
            case 28:
                agb agbVar = (agb) this.b;
                xdb xdbVar = (xdb) this.c;
                dw3 dw3Var = agbVar.P1;
                try {
                    charSequence = ((ClipboardManager) agbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(agbVar.getContext());
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
                if (charSequence != null) {
                    dw3Var.d.setText(charSequence.toString());
                    cw3 cw3Var = dw3Var.d;
                    cw3Var.setSelection(0, cw3Var.getText().length());
                }
                xdbVar.run();
                return;
            default:
                bjb bjbVar = (bjb) this.b;
                new mgb((Activity) this.c, bjbVar.c, true, bjbVar.y0, new lhb(bjbVar, (byte) 21), bjbVar.a).show();
                return;
        }
    }
}
