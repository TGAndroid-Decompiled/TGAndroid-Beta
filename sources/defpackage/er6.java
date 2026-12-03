package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class er6 implements Runnable {
    public final byte a = 0;
    public final MediaController b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final fb7 h;
    public final u87 n;
    public final u87 r;
    public final TL_stories.StoryItem s;
    public final Object w;

    public er6(MediaController mediaController, int i, int i2, long j, long j2, fb7 fb7Var, u87 u87Var, u87 u87Var2, TL_stories.StoryItem storyItem, naa naaVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = fb7Var;
        this.n = u87Var;
        this.r = u87Var2;
        this.s = storyItem;
        this.w = naaVar;
    }

    @Override
    public final void run() {
        long c2;
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (naa) obj);
                return;
            default:
                dw6 dw6Var = (dw6) obj;
                long j = this.e;
                long j2 = this.f;
                fb7 fb7Var = this.h;
                u87 u87Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = Integer.MIN_VALUE;
                tL_document.id = dw6Var.e;
                int i = this.d;
                tL_document.user_id = ygc.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                mka.x();
                mediaController.k1 = new File(dw6Var.a);
                qe4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = r70.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    r70.a.add(absolutePath);
                }
                byte[] bArr = null;
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = dw6Var.d;
                    mediaController.m1 = dw6Var.c;
                    mediaController.w1 = dw6Var.b;
                    mediaController.v1 = dw6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = fb7Var;
                    u87 u87Var2 = this.n;
                    if (u87Var2 == null) {
                        c2 = 0;
                    } else {
                        c2 = u87.c2(mediaController.i1, u87Var2.k, false, false);
                    }
                    mediaController.o1 = c2;
                    mediaController.i1 = i;
                    mediaController.r1 = u87Var;
                    mediaController.s1 = u87Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    if (file2.exists()) {
                        bArr = MediaController.getWaveform(file2.getAbsolutePath());
                    }
                    pl.e3(new d05(mediaController, file2, tL_document3, bArr, dw6Var, (byte) 20));
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    mediaController.g1 = null;
                    r70.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    MediaController.l0(false);
                    pl.e3(new zc2(mediaController, i, j, (byte) 2));
                    return;
                }
        }
    }

    public er6(MediaController mediaController, int i, dw6 dw6Var, int i2, long j, long j2, fb7 fb7Var, u87 u87Var, u87 u87Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = dw6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = fb7Var;
        this.n = u87Var;
        this.r = u87Var2;
        this.s = storyItem;
    }
}
