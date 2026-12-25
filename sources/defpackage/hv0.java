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
public final class hv0 extends j11 {
    public final int R1;
    public final String S1;
    public jtc T1;
    public final ev0 U1;
    public boolean V1;
    public boolean W1;
    public final o X1;
    public int Y1;

    public hv0(Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File file, TLRPC.WebPage webPage, z6c z6cVar, ww0 ww0Var, o oVar) {
        super(context, (e) null, false, false, z6cVar);
        ?? r11;
        int i2;
        gv0 U0;
        char c;
        char c2;
        TLRPC.TL_document tL_document;
        TLRPC.TL_photo tL_photo;
        int i3;
        TLRPC.TL_photo tL_photo2;
        this.V1 = false;
        this.W1 = false;
        this.R1 = i;
        this.S1 = lvc.r(cq7.w1(i).b2(Long.valueOf(j)));
        this.X1 = oVar;
        P0();
        this.B1 = cn.M(4.0f);
        this.C1 = cn.M(-10.0f);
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
                            int[] k1 = qh7.k1(botInlineResult);
                            tL_documentAttributeImageSize.w = k1[0];
                            tL_documentAttributeImageSize.h = k1[1];
                            tL_document2.attributes.add(tL_documentAttributeImageSize);
                            tL_documentAttributeFilename.file_name = "sticker.webp";
                            try {
                                if (botInlineResult.thumb != null) {
                                    Bitmap H = sz5.H(new File(mk4.B(4), Utilities.a(botInlineResult.thumb.url) + "." + sz5.x(botInlineResult.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H != null) {
                                        TLRPC.PhotoSize V = sz5.V(H, 90.0f, 90.0f, 55, false);
                                        if (V != null) {
                                            tL_document2.thumbs.add(V);
                                            tL_document2.flags |= 1;
                                        }
                                        H.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                rk4.g(th, true);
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
                            tL_documentAttributeAudio.duration = qh7.j1(botInlineResult);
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
                            int[] k12 = qh7.k1(botInlineResult);
                            tL_documentAttributeVideo.w = k12[0];
                            tL_documentAttributeVideo.h = k12[1];
                            tL_documentAttributeVideo.duration = qh7.j1(botInlineResult);
                            tL_documentAttributeVideo.supports_streaming = true;
                            tL_document2.attributes.add(tL_documentAttributeVideo);
                            try {
                                if (botInlineResult.thumb != null) {
                                    Bitmap H2 = sz5.H(new File(mk4.B(4), Utilities.a(botInlineResult.thumb.url) + "." + sz5.x(botInlineResult.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H2 != null) {
                                        TLRPC.PhotoSize V2 = sz5.V(H2, 90.0f, 90.0f, 55, false);
                                        if (V2 != null) {
                                            tL_document2.thumbs.add(V2);
                                            tL_document2.flags |= 1;
                                        }
                                        H2.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th2) {
                                rk4.g(th2, true);
                                break;
                            }
                            break;
                        case 5:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio2.duration = qh7.j1(botInlineResult);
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
                        int[] k13 = qh7.k1(botInlineResult);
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
                        tL_photo2 = epa.B(i).z(absolutePath, null, false);
                    } else {
                        i3 = 0;
                        tL_photo2 = null;
                    }
                    if (tL_photo2 == null) {
                        tL_photo2 = new TLRPC.TL_photo();
                        tL_photo2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        tL_photo2.file_reference = new byte[i3];
                        TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                        int[] k14 = qh7.k1(botInlineResult);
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
        gv0 gv0Var = U0;
        do1 do1Var = new do1(z6cVar, context, false);
        do1Var.setDelegate(new Object());
        do1Var.setCustomText(uo6.M0(2131752922, null));
        dg2 dg2Var = new dg2(context, i2);
        dg2Var.setDelegate(new Object());
        dg2Var.M3(gv0Var, null, false, false, false, false);
        LinearLayout j2 = hd9.j(context, r11);
        j2.addView(do1Var, eff.o(-1, -2));
        j2.addView(dg2Var, eff.o(-1, -2));
        ?? j5bVar = new j5b(context, null);
        this.U1 = j5bVar;
        j5bVar.O(s29.d(null, i2, j, d7c.I.o()));
        j5bVar.addView(j2, eff.d(-1, -1.0f, 119, 4.0f, 8.0f, 4.0f, 8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        d81 g = bxb.g(24, z6cVar, context, r11);
        g.i(uo6.M0(2131752921, null), false, r11);
        g.setOnClickListener(new uu0(this, tL_messages_preparedInlineMessage, oVar, i2, j, ww0Var));
        frameLayout.addView(g, eff.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.addView(frameLayout, eff.f(-2.0f, -1, 87, i5, 0, i5, 0));
        un9 un9Var = this.m1;
        int i6 = this.v0;
        un9Var.setPadding(i6, 0, i6, cn.M(68.0f) + r11);
        this.m1.z1();
        int i7 = d7c.U6;
        o0(d7c.u0(i7, this.K0));
        H(i7);
        this.T1.O(false);
    }

    public static defpackage.gv0 U0(int r4, long r5, org.telegram.tgnet.TLRPC.BotInlineResult r7, org.telegram.tgnet.TLRPC.TL_photo r8, org.telegram.tgnet.TLRPC.TL_document r9, org.telegram.tgnet.TLRPC.WebPage r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv0.U0(int, long, org.telegram.tgnet.TLRPC$BotInlineResult, org.telegram.tgnet.TLRPC$TL_photo, org.telegram.tgnet.TLRPC$TL_document, org.telegram.tgnet.TLRPC$WebPage):gv0");
    }

    public static void V0(Context context, int i, long j, String str, z6c z6cVar, ww0 ww0Var, o oVar) {
        ef efVar = new ef(3, null, context);
        efVar.r(500L);
        TLMethod_messages_getPreparedInlineMessage tLMethod_messages_getPreparedInlineMessage = new TLMethod_messages_getPreparedInlineMessage();
        tLMethod_messages_getPreparedInlineMessage.bot = cq7.w1(i).s1(j);
        tLMethod_messages_getPreparedInlineMessage.id = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getPreparedInlineMessage, new tu0(i, efVar, context, j, z6cVar, ww0Var, oVar));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.R1, 0, true, new c(this, (byte) 17), this.K0);
        this.T1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131752924, null);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (!this.V1 && !this.W1) {
            this.W1 = true;
            o oVar = this.X1;
            if (oVar != null) {
                oVar.a("USER_DECLINED", null);
            }
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (u0 != this.Y1) {
                this.Y1 = u0;
                o0(u0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int b;
        super.onCreate(bundle);
        un9 un9Var = this.m1;
        if (un9Var.getAdapter() == null) {
            b = 0;
        } else {
            b = un9Var.getAdapter().b();
        }
        un9Var.B0(Math.max(b - 1, 0));
    }
}
