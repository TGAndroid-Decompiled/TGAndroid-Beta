package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPreparedInlineMessage;
import org.telegram.ui.ActionBar.e;
public final class qt0 extends sz0 {
    public final int O1;
    public final String P1;
    public jmc Q1;
    public final nt0 R1;
    public boolean S1;
    public boolean T1;
    public final p U1;
    public int V1;

    public qt0(Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File file, TLRPC.WebPage webPage, k0c k0cVar, gv0 gv0Var, p pVar) {
        super(context, (e) null, false, false, k0cVar);
        ?? r11;
        int i2;
        pt0 U0;
        char c;
        char c2;
        TLRPC.TL_document tL_document;
        TLRPC.TL_photo tL_photo;
        int i3;
        TLRPC.TL_photo tL_photo2;
        this.S1 = false;
        this.T1 = false;
        this.O1 = i;
        this.P1 = moc.r(pk7.u1(i).Z1(Long.valueOf(j)));
        this.U1 = pVar;
        P0();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-10.0f);
        TLRPC.BotInlineResult botInlineResult = tL_messages_preparedInlineMessage.result;
        if (file != null && file.exists() && webPage == null) {
            String str = botInlineResult.type;
            String absolutePath = file.getAbsolutePath();
            str.getClass();
            boolean z = true;
            switch (str.hashCode()) {
                case -1890252483:
                    if (str.equals("sticker")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 102340:
                    if (str.equals("gif")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3143036:
                    if (str.equals("file")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 93166550:
                    if (str.equals("audio")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 106642994:
                    if (str.equals("photo")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 112202875:
                    if (str.equals("video")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 112386354:
                    if (str.equals("voice")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                    TLRPC.TL_document tL_document2 = new TLRPC.TL_document();
                    tL_document2.id = 0L;
                    tL_document2.size = 0L;
                    tL_document2.dc_id = 0;
                    tL_document2.mime_type = botInlineResult.content.mime_type;
                    tL_document2.file_reference = new byte[0];
                    tL_document2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_document2.attributes.add(tL_documentAttributeFilename);
                    switch (str.hashCode()) {
                        case -1890252483:
                            if (str.equals("sticker")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 102340:
                            if (str.equals("gif")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3143036:
                            if (str.equals("file")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 93166550:
                            if (str.equals("audio")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 112202875:
                            if (str.equals("video")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 112386354:
                            if (str.equals("voice")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                            tL_documentAttributeSticker.alt = "";
                            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tL_document2.attributes.add(tL_documentAttributeSticker);
                            TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                            int[] k1 = fc7.k1(botInlineResult);
                            tL_documentAttributeImageSize.w = k1[0];
                            tL_documentAttributeImageSize.h = k1[1];
                            tL_document2.attributes.add(tL_documentAttributeImageSize);
                            tL_documentAttributeFilename.file_name = "sticker.webp";
                            try {
                                if (botInlineResult.thumb != null) {
                                    Bitmap H = fu5.H(new File(uf4.B(4), Utilities.a(botInlineResult.thumb.url) + "." + fu5.x(botInlineResult.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H != null) {
                                        TLRPC.PhotoSize V = fu5.V(H, 90.0f, 90.0f, 55, false);
                                        if (V != null) {
                                            tL_document2.thumbs.add(V);
                                            tL_document2.flags |= 1;
                                        }
                                        H.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                zf4.g(th, true);
                                break;
                            }
                            break;
                        case 1:
                            tL_documentAttributeFilename.file_name = "animation.gif";
                            if (absolutePath.endsWith("mp4")) {
                                tL_document2.mime_type = "video/mp4";
                                tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                break;
                            } else {
                                tL_document2.mime_type = "image/gif";
                                break;
                            }
                        case 2:
                            int lastIndexOf = botInlineResult.content.mime_type.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                tL_documentAttributeFilename.file_name = "file.".concat(botInlineResult.content.mime_type.substring(lastIndexOf + 1));
                                break;
                            } else {
                                tL_documentAttributeFilename.file_name = "file";
                                break;
                            }
                        case 3:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio.duration = fc7.j1(botInlineResult);
                            tL_documentAttributeAudio.title = botInlineResult.title;
                            int i4 = tL_documentAttributeAudio.flags;
                            tL_documentAttributeAudio.flags = i4 | 1;
                            String str2 = botInlineResult.description;
                            if (str2 != null) {
                                tL_documentAttributeAudio.performer = str2;
                                tL_documentAttributeAudio.flags = i4 | 3;
                            }
                            tL_documentAttributeFilename.file_name = "audio.mp3";
                            tL_document2.attributes.add(tL_documentAttributeAudio);
                            break;
                        case 4:
                            tL_documentAttributeFilename.file_name = "video.mp4";
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                            int[] k12 = fc7.k1(botInlineResult);
                            tL_documentAttributeVideo.w = k12[0];
                            tL_documentAttributeVideo.h = k12[1];
                            tL_documentAttributeVideo.duration = fc7.j1(botInlineResult);
                            tL_documentAttributeVideo.supports_streaming = true;
                            tL_document2.attributes.add(tL_documentAttributeVideo);
                            try {
                                if (botInlineResult.thumb != null) {
                                    Bitmap H2 = fu5.H(new File(uf4.B(4), Utilities.a(botInlineResult.thumb.url) + "." + fu5.x(botInlineResult.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H2 != null) {
                                        TLRPC.PhotoSize V2 = fu5.V(H2, 90.0f, 90.0f, 55, false);
                                        if (V2 != null) {
                                            tL_document2.thumbs.add(V2);
                                            tL_document2.flags |= 1;
                                        }
                                        H2.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th2) {
                                zf4.g(th2, true);
                                break;
                            }
                            break;
                        case 5:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio2.duration = fc7.j1(botInlineResult);
                            tL_documentAttributeAudio2.voice = true;
                            tL_documentAttributeFilename.file_name = "audio.ogg";
                            tL_document2.attributes.add(tL_documentAttributeAudio2);
                            break;
                    }
                    if (tL_documentAttributeFilename.file_name == null) {
                        tL_documentAttributeFilename.file_name = "file";
                    }
                    if (tL_document2.mime_type == null) {
                        tL_document2.mime_type = "application/octet-stream";
                    }
                    if (tL_document2.thumbs.isEmpty()) {
                        TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                        int[] k13 = fc7.k1(botInlineResult);
                        tL_photoSize.w = k13[0];
                        z = true;
                        tL_photoSize.h = k13[1];
                        tL_photoSize.size = 0;
                        tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                        tL_photoSize.type = "x";
                        tL_document2.thumbs.add(tL_photoSize);
                        tL_document2.flags |= 1;
                    } else {
                        z = true;
                    }
                    tL_document = tL_document2;
                    tL_photo = null;
                    break;
                case 4:
                    if (file.exists()) {
                        i3 = 0;
                        tL_photo2 = pia.B(i).z(absolutePath, null, false);
                    } else {
                        i3 = 0;
                        tL_photo2 = null;
                    }
                    if (tL_photo2 == null) {
                        tL_photo2 = new TLRPC.TL_photo();
                        tL_photo2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        tL_photo2.file_reference = new byte[i3];
                        TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                        int[] k14 = fc7.k1(botInlineResult);
                        tL_photoSize2.w = k14[i3];
                        tL_photoSize2.h = k14[1];
                        tL_photoSize2.size = 1;
                        tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                        tL_photoSize2.type = "x";
                        tL_photo2.sizes.add(tL_photoSize2);
                    }
                    tL_photo = tL_photo2;
                    tL_document = null;
                    z = true;
                    break;
                default:
                    tL_photo = null;
                    tL_document = null;
                    break;
            }
            i2 = i;
            r11 = z;
            U0 = U0(i2, j, botInlineResult, tL_photo, tL_document, null);
        } else {
            r11 = 1;
            i2 = i;
            U0 = U0(i2, j, botInlineResult, null, null, webPage);
        }
        pt0 pt0Var = U0;
        im1 im1Var = new im1(k0cVar, context, false);
        im1Var.setDelegate(new Object());
        im1Var.setCustomText(wi6.M0(2131752954, null));
        yd2 yd2Var = new yd2(context, i2);
        yd2Var.setDelegate(new Object());
        yd2Var.L3(pt0Var, null, false, false, false, false);
        LinearLayout i5 = nu9.i(context, r11);
        i5.addView(im1Var, n6f.o(-1, -2));
        i5.addView(yd2Var, n6f.o(-1, -2));
        ?? oyaVar = new oya(context, null);
        this.R1 = oyaVar;
        oyaVar.P(cx8.d(null, i2, j, p0c.I.o()));
        oyaVar.addView(i5, n6f.d(-1, -1.0f, 119, 4.0f, 8.0f, 4.0f, 8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        l61 i6 = m0c.i(24, k0cVar, context, r11);
        i6.i(wi6.M0(2131752953, null), false, r11);
        i6.setOnClickListener(new dt0(this, tL_messages_preparedInlineMessage, pVar, i2, j, gv0Var));
        frameLayout.addView(i6, n6f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.addView(frameLayout, n6f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        bi9 bi9Var = this.j1;
        int i8 = this.s0;
        bi9Var.setPadding(i8, 0, i8, bm.M(68.0f) + r11);
        this.j1.z1();
        int i9 = p0c.U6;
        p0(p0c.u0(i9, this.H0));
        H(i9);
        this.Q1.O(false);
    }

    public static defpackage.pt0 U0(int r4, long r5, org.telegram.tgnet.TLRPC.BotInlineResult r7, org.telegram.tgnet.TLRPC.TL_photo r8, org.telegram.tgnet.TLRPC.TL_document r9, org.telegram.tgnet.TLRPC.WebPage r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt0.U0(int, long, org.telegram.tgnet.TLRPC$BotInlineResult, org.telegram.tgnet.TLRPC$TL_photo, org.telegram.tgnet.TLRPC$TL_document, org.telegram.tgnet.TLRPC$WebPage):pt0");
    }

    public static void V0(Context context, int i, long j, String str, k0c k0cVar, gv0 gv0Var, p pVar) {
        de deVar = new de(3, null, context);
        deVar.r(500L);
        TLMethod_messages_getPreparedInlineMessage tLMethod_messages_getPreparedInlineMessage = new TLMethod_messages_getPreparedInlineMessage();
        tLMethod_messages_getPreparedInlineMessage.bot = pk7.u1(i).q1(j);
        tLMethod_messages_getPreparedInlineMessage.id = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getPreparedInlineMessage, new ct0(i, deVar, context, j, k0cVar, gv0Var, pVar));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.O1, 0, true, new c(this, (byte) 17), this.H0);
        this.Q1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131752956, null);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (!this.S1 && !this.T1) {
            this.T1 = true;
            p pVar = this.U1;
            if (pVar != null) {
                pVar.a("USER_DECLINED", null);
            }
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (u0 != this.V1) {
                this.V1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int b;
        super.onCreate(bundle);
        bi9 bi9Var = this.j1;
        if (bi9Var.getAdapter() == null) {
            b = 0;
        } else {
            b = bi9Var.getAdapter().b();
        }
        bi9Var.B0(Math.max(b - 1, 0));
    }
}
