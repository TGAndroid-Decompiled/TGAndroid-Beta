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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class du0 extends d01 {
    public final int R1;
    public final String S1;
    public f8f T1;
    public final au0 U1;
    public boolean V1;
    public boolean W1;
    public final p X1;
    public int Y1;

    public du0(Context context, int i, long j, qfd qfdVar, File file, d5d d5dVar, ule uleVar, sv0 sv0Var, p pVar) {
        super(context, (e) null, false, false, uleVar);
        ?? r11;
        int i2;
        cu0 U0;
        char c;
        char c2;
        TLRPC.TL_document tL_document;
        TLRPC.TL_photo tL_photo;
        int i3;
        TLRPC.TL_photo tL_photo2;
        this.V1 = false;
        this.W1 = false;
        this.R1 = i;
        this.S1 = faf.r(mk7.w1(i).b2(Long.valueOf(j)));
        this.X1 = pVar;
        P0();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-10.0f);
        ntb ntbVar = qfdVar.result;
        if (file != null && file.exists() && d5dVar == null) {
            String str = ntbVar.type;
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
                    tL_document2.mime_type = ntbVar.content.mime_type;
                    tL_document2.file_reference = new byte[0];
                    tL_document2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                    ?? tLObject = new TLObject();
                    tL_document2.attributes.add(tLObject);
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
                            ?? tLObject2 = new TLObject();
                            tLObject2.alt = "";
                            tLObject2.stickerset = new TLObject();
                            tL_document2.attributes.add(tLObject2);
                            ?? tLObject3 = new TLObject();
                            int[] l1 = dc7.l1(ntbVar);
                            tLObject3.w = l1[0];
                            tLObject3.h = l1[1];
                            tL_document2.attributes.add(tLObject3);
                            tLObject.file_name = "sticker.webp";
                            try {
                                if (ntbVar.thumb != null) {
                                    Bitmap H = zt5.H(new File(pg4.B(4), Utilities.a(ntbVar.thumb.url) + "." + zt5.x(ntbVar.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H != null) {
                                        TLRPC.PhotoSize V = zt5.V(H, 90.0f, 90.0f, 55, false);
                                        if (V != null) {
                                            tL_document2.thumbs.add(V);
                                            tL_document2.flags |= 1;
                                        }
                                        H.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                ug4.g(th, true);
                                break;
                            }
                            break;
                        case 1:
                            tLObject.file_name = "animation.gif";
                            if (absolutePath.endsWith("mp4")) {
                                tL_document2.mime_type = "video/mp4";
                                tL_document2.attributes.add(new TLObject());
                                break;
                            } else {
                                tL_document2.mime_type = "image/gif";
                                break;
                            }
                        case 2:
                            int lastIndexOf = ntbVar.content.mime_type.lastIndexOf(47);
                            if (lastIndexOf != -1) {
                                tLObject.file_name = "file.".concat(ntbVar.content.mime_type.substring(lastIndexOf + 1));
                                break;
                            } else {
                                tLObject.file_name = "file";
                                break;
                            }
                        case 3:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio.duration = dc7.k1(ntbVar);
                            tL_documentAttributeAudio.title = ntbVar.title;
                            int i4 = tL_documentAttributeAudio.flags;
                            tL_documentAttributeAudio.flags = i4 | 1;
                            String str2 = ntbVar.description;
                            if (str2 != null) {
                                tL_documentAttributeAudio.performer = str2;
                                tL_documentAttributeAudio.flags = i4 | 3;
                            }
                            tLObject.file_name = "audio.mp3";
                            tL_document2.attributes.add(tL_documentAttributeAudio);
                            break;
                        case 4:
                            tLObject.file_name = "video.mp4";
                            ?? tLObject4 = new TLObject();
                            int[] l12 = dc7.l1(ntbVar);
                            tLObject4.w = l12[0];
                            tLObject4.h = l12[1];
                            tLObject4.duration = dc7.k1(ntbVar);
                            tLObject4.supports_streaming = true;
                            tL_document2.attributes.add(tLObject4);
                            try {
                                if (ntbVar.thumb != null) {
                                    Bitmap H2 = zt5.H(new File(pg4.B(4), Utilities.a(ntbVar.thumb.url) + "." + zt5.x(ntbVar.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                    if (H2 != null) {
                                        TLRPC.PhotoSize V2 = zt5.V(H2, 90.0f, 90.0f, 55, false);
                                        if (V2 != null) {
                                            tL_document2.thumbs.add(V2);
                                            tL_document2.flags |= 1;
                                        }
                                        H2.recycle();
                                        break;
                                    }
                                }
                            } catch (Throwable th2) {
                                ug4.g(th2, true);
                                break;
                            }
                            break;
                        case 5:
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                            tL_documentAttributeAudio2.duration = dc7.k1(ntbVar);
                            tL_documentAttributeAudio2.voice = true;
                            tLObject.file_name = "audio.ogg";
                            tL_document2.attributes.add(tL_documentAttributeAudio2);
                            break;
                    }
                    if (tLObject.file_name == null) {
                        tLObject.file_name = "file";
                    }
                    if (tL_document2.mime_type == null) {
                        tL_document2.mime_type = "application/octet-stream";
                    }
                    if (tL_document2.thumbs.isEmpty()) {
                        TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                        int[] l13 = dc7.l1(ntbVar);
                        tL_photoSize.w = l13[0];
                        z = true;
                        tL_photoSize.h = l13[1];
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
                        tL_photo2 = oha.B(i).z(absolutePath, null, false);
                    } else {
                        i3 = 0;
                        tL_photo2 = null;
                    }
                    if (tL_photo2 == null) {
                        tL_photo2 = new TLRPC.TL_photo();
                        tL_photo2.date = ConnectionsManager.getInstance(i).getCurrentTime();
                        tL_photo2.file_reference = new byte[i3];
                        TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                        int[] l14 = dc7.l1(ntbVar);
                        tL_photoSize2.w = l14[i3];
                        tL_photoSize2.h = l14[1];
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
            U0 = U0(i2, j, ntbVar, tL_photo, tL_document, null);
        } else {
            r11 = 1;
            i2 = i;
            U0 = U0(i2, j, ntbVar, null, null, d5dVar);
        }
        cu0 cu0Var = U0;
        pm1 pm1Var = new pm1(uleVar, context, false);
        pm1Var.setDelegate(new wki((byte) 14));
        pm1Var.setCustomText(fj6.M0(2131752922, null));
        zt0 zt0Var = new zt0(context, i2, (byte) 0);
        zt0Var.setDelegate(new ll2((byte) 15));
        zt0Var.P3(cu0Var, null, false, false, false, false);
        LinearLayout j2 = y69.j(context, r11);
        j2.addView(pm1Var, euh.o(-1, -2));
        j2.addView(zt0Var, euh.o(-1, -2));
        au0 au0Var = new au0(context, null, (byte) 0);
        this.U1 = au0Var;
        au0Var.O(tw8.d(null, i2, j, yle.I.o()));
        au0Var.addView(j2, euh.d(-1, -1.0f, 119, 4.0f, 8.0f, 4.0f, 8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        w61 h = mob.h(24, uleVar, context, r11);
        h.i(fj6.M0(2131752921, null), false, r11);
        h.setOnClickListener(new xt0(this, qfdVar, pVar, i2, j, sv0Var));
        frameLayout.addView(h, euh.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.addView(frameLayout, euh.f(-2.0f, -1, 87, i5, 0, i5, 0));
        ch9 ch9Var = this.m1;
        int i6 = this.v0;
        ch9Var.setPadding(i6, 0, i6, nm.M(68.0f) + r11);
        this.m1.z1();
        int i7 = yle.U6;
        p0(yle.u0(i7, this.K0));
        F(i7);
        this.T1.O(false);
    }

    public static defpackage.cu0 U0(int r4, long r5, defpackage.ntb r7, org.telegram.tgnet.TLRPC.TL_photo r8, org.telegram.tgnet.TLRPC.TL_document r9, defpackage.d5d r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du0.U0(int, long, ntb, org.telegram.tgnet.TLRPC$TL_photo, org.telegram.tgnet.TLRPC$TL_document, d5d):cu0");
    }

    public static void V0(Context context, int i, long j, String str, ule uleVar, sv0 sv0Var, p pVar) {
        ze zeVar = new ze(3, null, context);
        zeVar.r(500L);
        ?? tLMethod = new TLMethod();
        tLMethod.bot = mk7.w1(i).s1(j);
        tLMethod.id = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new rt0(i, zeVar, context, j, uleVar, sv0Var, pVar));
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.R1, 0, true, new d(this, (byte) 17), this.K0);
        this.T1 = f8fVar;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131752924, null);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (!this.V1 && !this.W1) {
            this.W1 = true;
            p pVar = this.X1;
            if (pVar != null) {
                pVar.a("USER_DECLINED", null);
            }
        }
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            if (u0 != this.Y1) {
                this.Y1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int b;
        super.onCreate(bundle);
        ch9 ch9Var = this.m1;
        if (ch9Var.getAdapter() == null) {
            b = 0;
        } else {
            b = ch9Var.getAdapter().b();
        }
        ch9Var.B0(Math.max(b - 1, 0));
    }
}
