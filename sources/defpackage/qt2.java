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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class qt2 implements cxc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qt2(cxc cxcVar, e eVar, int i, p88 p88Var) {
        this.a = (byte) 2;
        this.d = cxcVar;
        this.c = eVar;
        this.b = i;
        this.e = p88Var;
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
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                long j = ((TLRPC.Chat) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = fh2.T(chat);
                int i2 = this.b;
                if (!T) {
                    ef efVar = new ef(3, null, eVar.getContext());
                    efVar.r(250L);
                    cq7.w1(i2).R(eVar.getParentActivity(), chat.id, eVar, new rt2(efVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                cq7.w1(i2).d3(-j2, j, false, booleanValue, new a10(eVar, j2, (byte) 1));
                return;
            case 1:
                m54 m54Var = (m54) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = m54Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    m54Var.dismiss();
                    u51.g(eVar2, new dmb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                p88 p88Var = (p88) obj2;
                ((cxc) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    u51 Q = b61.Y().Q(2131624012, 36, uo6.M0(2131749168, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.T() == eVar3 && yuc.w0 == i) {
                    p88Var.run();
                    return;
                } else {
                    u51 Q2 = b61.Y().Q(2131623990, 36, uo6.M0(2131749169, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                mc6 mc6Var = (mc6) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                LaunchActivity.R();
                if (tL_storyAlbum == null) {
                    b61 Y = b61.Y();
                    if (Y != null) {
                        yw2.v(null, 2131744183, Y, 2131624248, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == yuc.h(launchActivity.S).e()) {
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
                lab labVar = (lab) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    b98.q(i, tL_starGiftUnique.slug, false);
                    b98.x(tL_starGiftUnique, uo6.a0(null, null, 2131749484, str2), null);
                    return;
                }
                zfb.v(i, false).O(tL_starGiftUnique.slug);
                labVar.run();
                b98.x(tL_starGiftUnique, uo6.a0(null, null, 2131749284, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                yoc yocVar = (yoc) obj3;
                qh7 qh7Var = (qh7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (yocVar.s() && yocVar.b(qh7Var, photoViewer.q5)) {
                        boolean z2 = photoViewer.p5;
                        t7 t7Var = photoViewer.s0;
                        if (z2) {
                            t7Var.S(20);
                            photoViewer.s0.u(19);
                            return;
                        }
                        t7Var.S(19);
                        photoViewer.s0.u(20);
                        return;
                    }
                    photoViewer.s0.u(19);
                    photoViewer.s0.u(20);
                    return;
                }
                return;
            case 6:
                v2a v2aVar = (v2a) obj4;
                mn0 mn0Var = (mn0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == v2aVar.M && v2aVar.y == mn0Var) {
                    Editable text = v2aVar.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (to2 to2Var : (to2[]) text.getSpans(0, text.length(), to2.class)) {
                            text.removeSpan(to2Var);
                        }
                        to2[] to2VarArr = (to2[]) spannableString.getSpans(0, spannableString.length(), to2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < to2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(to2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(to2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(to2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        v2aVar.L = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ndb ndbVar = (ndb) obj4;
                z08 z08Var = (z08) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    ndbVar.u2();
                    z08Var.a(Boolean.FALSE);
                    return;
                }
                cn.h3(new ys1(tL_starGiftUnique2.slug, this.b, new ut9(ndbVar, z08Var, (byte) 17), 0, (byte) 12), ndb.E3[0]);
                return;
            case 8:
                ndb ndbVar2 = (ndb) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                z08 z08Var2 = (z08) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ndbVar2.g2(arrayList2, i + 1, z08Var2);
                    return;
                }
                return;
            case 9:
                z71 z71Var = (z71) obj4;
                Context context = (Context) obj3;
                z6c z6cVar = (z6c) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z71Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a81.b(uo6.M0(2131744672, null), new qwa(this.b, context, z6cVar, savedStarGift, (byte) 6), z6cVar, null));
                    z71Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            case 10:
                a88 a88Var = (a88) obj3;
                se5 se5Var = (se5) obj2;
                cxc cxcVar = (cxc) obj;
                if (gwc.c(i, (String) obj4)) {
                    a88Var.dismiss();
                    cxcVar.a(null);
                    return;
                }
                cxcVar.a(se5Var);
                return;
            case 11:
                String str5 = (String) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                a88 a88Var2 = (a88) obj2;
                String str6 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str6)) {
                    gwc.h(i, str5, user.id);
                    fwc.j(fwc.k(), str6);
                    return;
                }
                gwc.a(i, str5);
                fwc.j(a88Var2.j(), str6);
                return;
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((cxc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public qt2(h01 h01Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = h01Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public qt2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public qt2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public qt2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
