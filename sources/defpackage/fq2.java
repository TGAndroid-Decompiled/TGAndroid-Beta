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
public final class fq2 implements rfc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, sua suaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = suaVar;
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
                boolean T = de2.T(chat);
                int i2 = this.b;
                if (!T) {
                    ie ieVar = new ie(3, null, eVar.getContext());
                    ieVar.q(250L);
                    ye7.t1(i2).R(eVar.getParentActivity(), chat.id, eVar, new gq2(ieVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                ye7.t1(i2).a3(-j2, j, false, booleanValue, new jz(eVar, j2, (byte) 1));
                return;
            case 1:
                qz3 qz3Var = (qz3) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = qz3Var.m1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    qz3Var.dismiss();
                    v31.g(eVar2, new i6b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                s26 s26Var = (s26) obj2;
                ((qua) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    v31 Q = d41.Y().Q(2131624012, 36, nd6.M0(2131749248, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && aec.t0 == i) {
                    s26Var.run();
                    return;
                } else {
                    v31 Q2 = d41.Y().Q(2131623990, 36, nd6.M0(2131749249, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                hi5 hi5Var = (hi5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    d41 Y = d41.Y();
                    if (Y != null) {
                        ht2.v(null, 2131744355, Y, 2131624231, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == aec.h(launchActivity.P).e()) {
                        z = true;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.t0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                sua suaVar = (sua) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    nv7.o(i, tL_starGiftUnique.slug, false);
                    nv7.v(tL_starGiftUnique, nd6.a0(null, null, 2131749549, str2));
                    return;
                }
                e0b.v(i, false).O(tL_starGiftUnique.slug);
                suaVar.run();
                nv7.v(tL_starGiftUnique, nd6.a0(null, null, 2131749352, str2));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                b8c b8cVar = (b8c) obj3;
                s67 s67Var = (s67) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (b8cVar.r() && b8cVar.a(s67Var, photoViewer.n5)) {
                        boolean z2 = photoViewer.m5;
                        r7 r7Var = photoViewer.p0;
                        if (z2) {
                            r7Var.S(20);
                            photoViewer.p0.u(19);
                            return;
                        }
                        r7Var.S(19);
                        photoViewer.p0.u(20);
                        return;
                    }
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                    return;
                }
                return;
            case 6:
                cp9 cp9Var = (cp9) obj4;
                ml0 ml0Var = (ml0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == cp9Var.J && cp9Var.y == ml0Var) {
                    Editable text = cp9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (ml2 ml2Var : (ml2[]) text.getSpans(0, text.length(), ml2.class)) {
                            text.removeSpan(ml2Var);
                        }
                        ml2[] ml2VarArr = (ml2[]) spannableString.getSpans(0, spannableString.length(), ml2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < ml2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(ml2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(ml2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(ml2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        cp9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                y51 y51Var = (y51) obj4;
                Context context = (Context) obj3;
                wqb wqbVar = (wqb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y51Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) z51.b(nd6.M0(2131744844, null), new yha(this.b, context, wqbVar, savedStarGift, (byte) 4), wqbVar, null));
                    y51Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.d0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((rfc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public fq2(qz3 qz3Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = qz3Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public fq2(qua quaVar, e eVar, int i, s26 s26Var) {
        this.a = (byte) 2;
        this.d = quaVar;
        this.c = eVar;
        this.b = i;
        this.e = s26Var;
    }

    public fq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public fq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
