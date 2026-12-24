package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_setAuthorizationTTL;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
public final class b09 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public b09(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        yaa yaaVar;
        boolean[] zArr;
        mnd mndVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        dfb j;
        mnd mndVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        q2b q2bVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.g7;
                b41.e();
                s11.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.g7;
                long j2 = profileActivity.e1;
                long j3 = profileActivity.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                xf2 xf2Var = new xf2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                xf2Var.Y0 = new x09(profileActivity, chat, xf2Var);
                profileActivity.presentFragment(xf2Var);
                return;
            case 2:
                d89 d89Var = (d89) this.b;
                t64 t64Var = (t64) this.c;
                if (d89Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, d89Var.getValue());
                    ck6 ck6Var = (ck6) t64Var.b;
                    TLRPC.User user = (TLRPC.User) t64Var.c;
                    if (ck6Var.getLocationController().h(ck6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ck6Var.getParentActivity());
                        alertDialog$Builder.a.S = wi6.M0(2131745037, null);
                        alertDialog$Builder.a.U = wi6.M0(2131745038, null);
                        alertDialog$Builder.j(wi6.M0(2131745039, null), new wf(ck6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        ck6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        ck6Var.O.M = true;
                        ck6Var.c.setImageResource(2131232225);
                        ck6Var.s0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        ck6Var.getLocationController().o(max, ck6Var.m0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        d89Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                q89 q89Var = (q89) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = q89Var.a[0].getText().toString();
                String obj2 = q89Var.a[3].getText().toString();
                String obj3 = q89Var.a[2].getText().toString();
                String obj4 = q89Var.a[1].getText().toString();
                String obj5 = q89Var.a[4].getText().toString();
                try {
                    if (q89Var.w == 3) {
                        rd6 a = l89.a();
                        a.o(q89Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        q89Var.b0(context, a.c().e());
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
                    if (q89Var.w == 2) {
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
                        q89Var.b0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                m99 m99Var = (m99) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = bm.D0(m99Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        bm.X(context2).startActivityForResult(Intent.createChooser(intent, m99Var.k0.getText()), 500);
                        return;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 5:
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) this.b);
                Intent createChooser = Intent.createChooser(intent2, wi6.M0(2131745042, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                ig9 ig9Var = (ig9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = ig9Var.O1;
                if (!arrayList.isEmpty()) {
                    o75 o75Var = ig9Var.R1;
                    if (!o75Var.R) {
                        o75Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(qi3.n(tL_myBoost.peer)));
                        }
                        vo0.a(chat2.id, arrayList2, new pv0(ig9Var, chat2, arrayList2, hashSet, (byte) 18), new qc7(ig9Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                go9 go9Var = (go9) this.b;
                fo9 fo9Var = (fo9) this.c;
                g16 I = g16.I(go9Var.c, go9Var.H0, go9Var.R1);
                I.b(2131231902, wi6.M0(2131745728, null), new ao9(fo9Var, (byte) 3), false);
                I.b(2131231900, wi6.M0(2131745732, null), new ao9(fo9Var, (byte) 4), false);
                I.b(2131231901, wi6.M0(2131745730, null), new ao9(fo9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, bm.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((sr9) this.b).k0((Context) this.c, view);
                return;
            case 9:
                yaa yaaVar2 = (yaa) this.b;
                Context context3 = (Context) this.c;
                if (yaaVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    n2a n2aVar = new n2a(yaaVar2, zArr2, (byte) 4);
                    Pattern pattern = dk.a;
                    if (context3 == null) {
                        yaaVar = yaaVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = p0c.v0(null, p0c.d5, false);
                        int v02 = p0c.v0(null, p0c.b5, false);
                        p0c.v0(null, p0c.sj, false);
                        p0c.v0(null, p0c.wj, false);
                        p0c.v0(null, p0c.y8, false);
                        p0c.v0(null, p0c.A8, false);
                        p0c.v0(null, p0c.c6, false);
                        int v03 = p0c.v0(null, p0c.Bi, false);
                        int v04 = p0c.v0(null, p0c.xi, false);
                        int v05 = p0c.v0(null, p0c.zi, false);
                        mnd mndVar3 = new mnd(context3, (k0c) null);
                        ((ry0) mndVar3.b).u0 = false;
                        uz7 uz7Var = new uz7(context3, null);
                        uz7Var.setTextColor(v0);
                        uz7Var.setTextOffset(bm.M(10.0f));
                        uz7Var.setItemCount(5);
                        uz7 uz7Var2 = new uz7(context3, null);
                        uz7Var2.setItemCount(5);
                        uz7Var2.setTextColor(v0);
                        uz7Var2.setTextOffset(-bm.M(10.0f));
                        uz7 uz7Var3 = new uz7(context3, null);
                        uz7Var3.setItemCount(5);
                        uz7Var3.setTextColor(v0);
                        uz7Var3.setTextOffset(-bm.M(34.0f));
                        ui uiVar = new ui(context3, uz7Var, uz7Var2, uz7Var3, (byte) 4);
                        uiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        uiVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(wi6.M0(2131745110, null));
                        textView.setTextColor(v0);
                        xu2.r(textView, 1, 20.0f);
                        frameLayout.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        uiVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 4);
                        linearLayout.addView(uz7Var, n6f.l(0.5f, 0, 270));
                        uz7Var.setMinValue(0);
                        uz7Var.setMaxValue(365);
                        uz7Var.setWrapSelectorWheel(false);
                        uz7Var.setFormatter(new vg((byte) 4));
                        cf cfVar = new cf(uz7Var, uz7Var2, uz7Var3, (byte) 2);
                        uz7Var.setOnValueChangedListener(cfVar);
                        uz7Var2.setMinValue(0);
                        uz7Var2.setMaxValue(23);
                        linearLayout.addView(uz7Var2, n6f.l(0.2f, 0, 270));
                        uz7Var2.setFormatter(new vg((byte) 5));
                        uz7Var2.setOnValueChangedListener(cfVar);
                        uz7Var3.setMinValue(0);
                        uz7Var3.setMaxValue(59);
                        uz7Var3.setValue(0);
                        uz7Var3.setFormatter(new vg((byte) 6));
                        linearLayout.addView(uz7Var3, n6f.l(0.3f, 0, 270));
                        uz7Var3.setOnValueChangedListener(cfVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            mndVar = mndVar3;
                            long j4 = currentTimeMillis * 1000;
                            zArr = zArr2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            yaaVar = yaaVar2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                uz7Var3.setValue(calendar.get(12));
                                uz7Var2.setValue(calendar.get(11));
                                uz7Var.setValue(timeInMillis);
                            }
                        } else {
                            yaaVar = yaaVar2;
                            zArr = zArr2;
                            mndVar = mndVar3;
                        }
                        dk.g(null, null, 0L, 0L, 0, uz7Var, uz7Var2, uz7Var3);
                        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(bm.o());
                        int M = bm.M(8.0f);
                        acVar.setBackgroundDrawable(p0c.h0(M, M, M, M, v04, v05, v05));
                        acVar.setText(wi6.M0(2131745112, null));
                        uiVar.addView(acVar, n6f.t(-1, 48, 83, 16, 15, 16, 16));
                        mnd mndVar4 = mndVar;
                        mndVar2 = mndVar4;
                        acVar.setOnClickListener(new rg(uz7Var, uz7Var2, uz7Var3, calendar, n2aVar, mndVar4, (byte) 1));
                        ry0 ry0Var = (ry0) mndVar2.b;
                        ry0Var.N = uiVar;
                        ry0Var.show();
                        ry0Var.p0(v02);
                        ry0Var.G(v02);
                    }
                    yaa yaaVar3 = yaaVar;
                    bg bgVar = new bg(yaaVar3, zArr, (byte) 14);
                    ry0 ry0Var2 = (ry0) mndVar2.b;
                    ry0Var2.G0 = bgVar;
                    ry0Var2.show();
                    yaaVar3.x = ry0Var2;
                    yaaVar3.a(false);
                    return;
                }
                return;
            case 10:
                dda ddaVar = (dda) this.b;
                r71 r71Var = (r71) this.c;
                HashSet hashSet2 = ddaVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = ddaVar.P1.l;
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
                    r71Var.a(arrayList3);
                    ddaVar.dismiss();
                    return;
                }
                return;
            case 11:
                r8b r8bVar = ((cda) this.b).c.P1;
                r8bVar.e = !r8bVar.e;
                ((bda) this.c).run();
                r8bVar.k(true);
                return;
            case 12:
                gda gdaVar = (gda) this.b;
                wu7 wu7Var = (wu7) this.c;
                if (gdaVar.Q1.g() != 0) {
                    wu7Var.a(new ArrayList(gdaVar.R1.values()));
                    gdaVar.dismiss();
                    return;
                }
                return;
            case 13:
                efa efaVar = (efa) this.b;
                co9 co9Var = (co9) this.c;
                l61 l61Var = efaVar.l1;
                if (l61Var.e0 && !l61Var.R) {
                    bm.x1(efaVar.i1);
                    l61Var.setLoading(true);
                    co9Var.a(efaVar.u1);
                    return;
                }
                return;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.J0.run();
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
                TLMethod_account_setAuthorizationTTL tLMethod_account_setAuthorizationTTL = new TLMethod_account_setAuthorizationTTL();
                tLMethod_account_setAuthorizationTTL.authorization_ttl_days = i;
                sessionsActivity.s = i;
                dma dmaVar = sessionsActivity.a;
                if (dmaVar != null) {
                    dmaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(tLMethod_account_setAuthorizationTTL, new eh2((byte) 0));
                return;
            case 15:
                dxa dxaVar = (dxa) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        dxaVar.V(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                m0b m0bVar = (m0b) this.b;
                l0b l0bVar = (l0b) this.c;
                String str2 = l0bVar.a;
                if (!l0bVar.m0) {
                    if (!l0bVar.o0) {
                        if (l0bVar.n0) {
                            DictationAsr.f0(str2);
                            if (DictationAsr.M()) {
                                DictationAsr.C0(str2);
                            } else {
                                DictationAsr.E0(str2, true);
                            }
                        } else {
                            DictationAsr.E(l0bVar.I, str2);
                        }
                    }
                } else if (DictationAsr.M()) {
                    DictationAsr.C0(str2);
                } else {
                    DictationAsr.E0(str2, !DictationAsr.Q(str2));
                }
                l0bVar.f();
                m0bVar.j0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(fbb.L0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                u2b u2bVar = (u2b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                o2b o2bVar = u2bVar.f2;
                int i5 = u2bVar.q2;
                if (i5 == 2) {
                    o2bVar.setPreviewingAttributes(arrayList5);
                    u2bVar.X0(1);
                    return;
                } else if (i5 == 1) {
                    q2b q2bVar2 = new q2b(o2bVar.getUpgradeBackdropAttribute(), o2bVar.getUpgradePatternAttribute(), o2bVar.getUpgradeImageViewAttribute());
                    u2bVar.k2 = q2bVar2;
                    o2bVar.setPreviewAttributes(q2bVar2);
                    u2bVar.X0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                q2b q2bVar3 = (q2b) this.c;
                u2b u2bVar2 = ((p2b) this.b).Q;
                int i6 = u2bVar2.q2;
                o2b o2bVar2 = u2bVar2.f2;
                if (i6 == 1) {
                    u2bVar2.k2 = new q2b(o2bVar2.getUpgradeBackdropAttribute(), o2bVar2.getUpgradePatternAttribute(), o2bVar2.getUpgradeImageViewAttribute());
                    u2bVar2.X0(2);
                }
                int i7 = u2bVar2.a2.s;
                q2b q2bVar4 = u2bVar2.k2;
                if (q2bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = q2bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = q2bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = q2bVar4.b;
                    if (i7 == 1) {
                        q2bVar = new q2b(q2bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        q2bVar = new q2b(stargiftattributebackdrop, q2bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        q2bVar = new q2b(stargiftattributebackdrop, stargiftattributepattern, q2bVar3.c);
                    }
                }
                u2bVar2.k2 = q2bVar;
                o2bVar2.setPreviewAttributes(q2bVar);
                u2bVar2.Z0();
                return;
            case 20:
                ((o6b) this.b).v2((CharSequence) this.c);
                return;
            case 21:
                o6b o6bVar = (o6b) this.b;
                boolean z2 = !o6bVar.y3;
                o6bVar.y3 = z2;
                ((dj2) this.c).c(z2, true);
                return;
            case 22:
                s11.w(((o6b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 23:
                s11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                pdb pdbVar = ((ucb) this.b).e0;
                pdbVar.getOrCreateStoryViewer().G(pdbVar.getParentActivity(), ((mdb) this.c).b(), pdbVar.D0, gib.a(pdbVar.T));
                return;
            case 25:
                ycb ycbVar = (ycb) this.b;
                tb6 tb6Var = (tb6) this.c;
                int i8 = ycbVar.c;
                zcb zcbVar = ycbVar.d;
                oo4 oo4Var = ycbVar.a;
                if (oo4Var.c) {
                    ArrayList arrayList6 = zcbVar.n;
                    xg0 xg0Var = zcbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((ycb) arrayList6.get(i9)).a.c || !((ycb) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    zcbVar.f();
                    if (z) {
                        bm.D3(oo4Var);
                        return;
                    }
                    oo4Var.setChecked(!oo4Var.b);
                    tb6Var.n = oo4Var.b;
                    zcbVar.b.z();
                    if (zcbVar.r.c > 0 && i8 < xg0Var.d.size()) {
                        ((tb6) xg0Var.d.get(i8)).n = oo4Var.b;
                        xg0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                gfb gfbVar = (gfb) this.b;
                o62 o62Var = (o62) this.c;
                dfb[] dfbVarArr = gfbVar.I;
                if (dfbVarArr != null && dfbVarArr.length != 0 && gfbVar.J != null && (j = gfbVar.j(gfbVar.o0, gfbVar.p0)) != null) {
                    o62Var.a(j);
                    return;
                }
                return;
            case 27:
                fz2.e().l(((jgb) this.b).r.c2);
                fz2.e().n((reb) this.c);
                return;
            case 28:
                vkb vkbVar = (vkb) this.b;
                ijb ijbVar = (ijb) this.c;
                bx3 bx3Var = vkbVar.P1;
                try {
                    charSequence = ((ClipboardManager) vkbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vkbVar.getContext());
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                if (charSequence != null) {
                    bx3Var.d.setText(charSequence.toString());
                    ax3 ax3Var = bx3Var.d;
                    ax3Var.setSelection(0, ax3Var.getText().length());
                }
                ijbVar.run();
                return;
            default:
                xnb xnbVar = (xnb) this.b;
                new hlb((Activity) this.c, xnbVar.c, true, xnbVar.y0, new hmb(xnbVar, (byte) 21), xnbVar.a).show();
                return;
        }
    }
}
