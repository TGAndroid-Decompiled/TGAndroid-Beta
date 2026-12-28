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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class vq2 implements d8f {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vq2(d8f d8fVar, e eVar, int i, r18 r18Var) {
        this.a = (byte) 2;
        this.d = d8fVar;
        this.c = eVar;
        this.b = i;
        this.e = r18Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                tub tubVar = (tub) obj3;
                long j = ((tub) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = pe2.T(tubVar);
                int i2 = this.b;
                if (!T) {
                    ze zeVar = new ze(3, null, eVar.getContext());
                    zeVar.r(250L);
                    gj7.w1(i2).R(eVar.getParentActivity(), tubVar.id, eVar, new wq2(zeVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = tubVar.id;
                gj7.w1(i2).d3(-j2, j, false, booleanValue, new j00(eVar, j2, (byte) 1));
                return;
            case 1:
                e24 e24Var = (e24) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = e24Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    e24Var.dismiss();
                    n41.g(eVar2, new nbb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                r18 r18Var = (r18) obj2;
                ((d8f) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    n41 Q = u41.Y().Q(2131624012, 36, ki6.M0(2131749168, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.T() == eVar3 && b6f.w0 == i) {
                    r18Var.run();
                    return;
                } else {
                    n41 Q2 = u41.Y().Q(2131623990, 36, ki6.M0(2131749169, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                j66 j66Var = (j66) obj3;
                Long l = (Long) obj2;
                xrc xrcVar = (xrc) obj;
                String str = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                LaunchActivity.R();
                if (xrcVar == null) {
                    u41 Y = u41.Y();
                    if (Y != null) {
                        du2.v(null, 2131744183, Y, 2131624248, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == b6f.h(launchActivity.S).e()) {
                        z = true;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.u0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                a0b a0bVar = (a0b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    d28.q(i, tL_starGiftUnique.slug, false);
                    d28.x(tL_starGiftUnique, ki6.a0(null, null, 2131749484, str2), null);
                    return;
                }
                o5b.v(i, false).O(tL_starGiftUnique.slug);
                a0bVar.run();
                d28.x(tL_starGiftUnique, ki6.a0(null, null, 2131749284, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                i0f i0fVar = (i0f) obj3;
                xa7 xa7Var = (xa7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (i0fVar.t() && i0fVar.b(xa7Var, photoViewer.q5)) {
                        boolean z2 = photoViewer.p5;
                        r7 r7Var = photoViewer.s0;
                        if (z2) {
                            r7Var.S(20);
                            photoViewer.s0.u(19);
                            return;
                        }
                        r7Var.S(19);
                        photoViewer.s0.u(20);
                        return;
                    }
                    photoViewer.s0.u(19);
                    photoViewer.s0.u(20);
                    return;
                }
                return;
            case 6:
                hu9 hu9Var = (hu9) obj4;
                nm0 nm0Var = (nm0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == hu9Var.M && hu9Var.y == nm0Var) {
                    Editable text = hu9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (yl2 yl2Var : (yl2[]) text.getSpans(0, text.length(), yl2.class)) {
                            text.removeSpan(yl2Var);
                        }
                        yl2[] yl2VarArr = (yl2[]) spannableString.getSpans(0, spannableString.length(), yl2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < yl2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(yl2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(yl2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(yl2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        hu9Var.L = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                c3b c3bVar = (c3b) obj4;
                bg7 bg7Var = (bg7) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    c3bVar.u2();
                    bg7Var.a(Boolean.FALSE);
                    return;
                }
                nm.i3(new ir1(tL_starGiftUnique2.slug, this.b, new jl9(c3bVar, bg7Var, (byte) 17), 0, (byte) 12), c3b.E3[0]);
                return;
            case 8:
                c3b c3bVar2 = (c3b) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                bg7 bg7Var2 = (bg7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    c3bVar2.g2(arrayList2, i + 1, bg7Var2);
                    return;
                }
                return;
            case 9:
                r61 r61Var = (r61) obj4;
                Context context = (Context) obj3;
                wie wieVar = (wie) obj2;
                dmc dmcVar = (dmc) obj;
                if (dmcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(r61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) s61.b(ki6.M0(2131744672, null), new yma(this.b, context, wieVar, dmcVar, (byte) 6), wieVar, null));
                    r61Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            case 10:
                c18 c18Var = (c18) obj3;
                ma5 ma5Var = (ma5) obj2;
                d8f d8fVar = (d8f) obj;
                if (h7f.c(i, (String) obj4)) {
                    c18Var.dismiss();
                    d8fVar.a(null);
                    return;
                }
                d8fVar.a(ma5Var);
                return;
            case 11:
                String str5 = (String) obj4;
                qzc qzcVar = (qzc) obj3;
                c18 c18Var2 = (c18) obj2;
                String str6 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str6)) {
                    h7f.h(i, str5, qzcVar.id);
                    f7f.j(f7f.k(), str6);
                    return;
                }
                h7f.a(i, str5);
                f7f.j(c18Var2.i(), str6);
                return;
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((d8f) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public vq2(dz0 dz0Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = dz0Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public vq2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public vq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public vq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
