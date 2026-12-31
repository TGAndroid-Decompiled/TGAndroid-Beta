package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class hp2 implements yjf {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hp2(yjf yjfVar, e eVar, int i, az7 az7Var) {
        this.a = (byte) 2;
        this.d = yjfVar;
        this.c = eVar;
        this.b = i;
        this.e = az7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                iqb iqbVar = (iqb) obj3;
                long j = ((iqb) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = gd2.T(iqbVar);
                int i2 = this.b;
                if (!T) {
                    bf bfVar = new bf(3, null, eVar.getContext());
                    bfVar.r(250L);
                    gg7.w1(i2).R(eVar.getParentActivity(), iqbVar.id, eVar, new ip2(bfVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = iqbVar.id;
                gg7.w1(i2).b3(-j2, j, false, booleanValue, new f00(eVar, j2, (byte) 1));
                return;
            case 1:
                l04 l04Var = (l04) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = l04Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    l04Var.dismiss();
                    c41.g(eVar2, new f6b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                az7 az7Var = (az7) obj2;
                ((yjf) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    c41 Q = j41.Y().Q(2131624012, 36, rf6.M0(2131749168, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.T() == eVar3 && zhf.w0 == i) {
                    az7Var.run();
                    return;
                } else {
                    c41 Q2 = j41.Y().Q(2131623990, 36, rf6.M0(2131749169, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                b36 b36Var = (b36) obj3;
                Long l = (Long) obj2;
                c0d c0dVar = (c0d) obj;
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                LaunchActivity.R();
                if (c0dVar == null) {
                    j41 Y = j41.Y();
                    if (Y != null) {
                        os2.v(null, 2131744148, Y, 2131624248, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() != zhf.h(launchActivity.S).e()) {
                        z = false;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.u0(new ProfileActivity(bundle, null));
                return;
            case 4:
                nxc nxcVar = (nxc) obj4;
                String str2 = (String) obj3;
                iva ivaVar = (iva) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    mz7.q(i, nxcVar.slug, false);
                    mz7.x(nxcVar, rf6.a0(null, null, 2131749484, str2), null);
                    return;
                }
                l0b.v(i, false).O(nxcVar.slug);
                ivaVar.run();
                mz7.x(nxcVar, rf6.a0(null, null, 2131749284, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                ecf ecfVar = (ecf) obj3;
                z77 z77Var = (z77) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (ecfVar.w() && ecfVar.c(z77Var, photoViewer.q5)) {
                        boolean z2 = photoViewer.p5;
                        t7 t7Var = photoViewer.s0;
                        if (z2) {
                            t7Var.T(20);
                            photoViewer.s0.u(19);
                            return;
                        }
                        t7Var.T(19);
                        photoViewer.s0.u(20);
                        return;
                    }
                    photoViewer.s0.u(19);
                    photoViewer.s0.u(20);
                    return;
                }
                return;
            case 6:
                cq9 cq9Var = (cq9) obj4;
                hm0 hm0Var = (hm0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == cq9Var.M && cq9Var.y == hm0Var) {
                    Editable text = cq9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (mk2 mk2Var : (mk2[]) text.getSpans(0, text.length(), mk2.class)) {
                            text.removeSpan(mk2Var);
                        }
                        mk2[] mk2VarArr = (mk2[]) spannableString.getSpans(0, spannableString.length(), mk2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < mk2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(mk2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(mk2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(mk2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        cq9Var.L = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                zxa zxaVar = (zxa) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                av6 av6Var = (av6) obj2;
                if (((Boolean) obj).booleanValue()) {
                    zxaVar.h2(arrayList2, i + 1, av6Var);
                    return;
                }
                return;
            case 8:
                zxa zxaVar2 = (zxa) obj4;
                av6 av6Var2 = (av6) obj3;
                nxc nxcVar2 = (nxc) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    zxaVar2.v2();
                    av6Var2.a(Boolean.FALSE);
                    return;
                }
                pm.i3(new rq1(nxcVar2.slug, this.b, new li9(zxaVar2, av6Var2, (byte) 16), 0, (byte) 12), zxa.E3[0]);
                return;
            case 9:
                g61 g61Var = (g61) obj4;
                Context context = (Context) obj3;
                wue wueVar = (wue) obj2;
                etc etcVar = (etc) obj;
                if (etcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) h61.b(rf6.M0(2131744637, null), new mga(this.b, context, wueVar, etcVar, (byte) 7), wueVar, null));
                    g61Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            case 10:
                paf pafVar = (paf) obj4;
                String str5 = (String) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj2;
                String str6 = (String) obj;
                int i4 = pafVar.R1;
                int i5 = this.b;
                if (i5 == i4) {
                    String i6 = LocalTranslate.i(str6);
                    if (i6 == null) {
                        if (pafVar.N1) {
                            pafVar.dismiss();
                            return;
                        }
                        iaf iafVar = pafVar.v1.f;
                        String str7 = pafVar.u1;
                        pafVar.t1 = str7;
                        iafVar.setText(paf.H0(str7, null, null));
                        return;
                    } else if (i6.equals(str5)) {
                        pafVar.N1 = false;
                        pafVar.y1.setText(pafVar.J0(tL_textWithEntities));
                        pafVar.S0();
                        pafVar.G1.D(pafVar.x1);
                        return;
                    } else {
                        LocalTranslate.d(i6, str5, new x9f(pafVar, i5, tL_textWithEntities, i6, str5, (byte) 0), new y9f(pafVar, i5, (byte) 0));
                        return;
                    }
                }
                return;
            case 11:
                ly7 ly7Var = (ly7) obj3;
                t75 t75Var = (t75) obj2;
                yjf yjfVar = (yjf) obj;
                if (cjf.c(i, (String) obj4)) {
                    ly7Var.dismiss();
                    yjfVar.a(null);
                    return;
                }
                yjfVar.a(t75Var);
                return;
            case 12:
                String str8 = (String) obj4;
                s8d s8dVar = (s8d) obj3;
                ly7 ly7Var2 = (ly7) obj2;
                String str9 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str9)) {
                    cjf.h(i, str8, s8dVar.id);
                    bjf.j(bjf.k(), str9);
                    return;
                }
                cjf.a(i, str8);
                bjf.j(ly7Var2.j(), str9);
                return;
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((yjf) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public hp2(sy0 sy0Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = sy0Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public hp2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public hp2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public hp2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
