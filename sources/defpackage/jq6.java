package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jq6 implements Runnable {
    public final byte a = 0;
    public final MediaController b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final la7 h;
    public final z77 n;
    public final z77 r;
    public final TL_stories.StoryItem s;
    public final Object w;

    public jq6(MediaController mediaController, int i, int i2, long j, long j2, la7 la7Var, z77 z77Var, z77 z77Var2, TL_stories.StoryItem storyItem, u9a u9aVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = la7Var;
        this.n = z77Var;
        this.r = z77Var2;
        this.s = storyItem;
        this.w = u9aVar;
    }

    @Override
    public final void run() {
        long b2;
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (u9a) obj);
                return;
            default:
                iv6 iv6Var = (iv6) obj;
                long j = this.e;
                long j2 = this.f;
                la7 la7Var = this.h;
                z77 z77Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = Integer.MIN_VALUE;
                tL_document.id = iv6Var.e;
                int i = this.d;
                tL_document.user_id = yfc.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                sja.x();
                mediaController.k1 = new File(iv6Var.a);
                ud4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = d70.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    d70.a.add(absolutePath);
                }
                byte[] bArr = null;
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = iv6Var.d;
                    mediaController.m1 = iv6Var.c;
                    mediaController.w1 = iv6Var.b;
                    mediaController.v1 = iv6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = la7Var;
                    z77 z77Var2 = this.n;
                    if (z77Var2 == null) {
                        b2 = 0;
                    } else {
                        b2 = z77.b2(mediaController.i1, z77Var2.k, false, false);
                    }
                    mediaController.o1 = b2;
                    mediaController.i1 = i;
                    mediaController.r1 = z77Var;
                    mediaController.s1 = z77Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    if (file2.exists()) {
                        bArr = MediaController.getWaveform(file2.getAbsolutePath());
                    }
                    gl.d3(new hz4(mediaController, file2, tL_document3, bArr, iv6Var, (byte) 20));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    mediaController.g1 = null;
                    d70.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                    MediaController.l0(false);
                    gl.d3(new mc2(mediaController, i, j, (byte) 2));
                    return;
                }
        }
    }

    public jq6(MediaController mediaController, int i, iv6 iv6Var, int i2, long j, long j2, la7 la7Var, z77 z77Var, z77 z77Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = iv6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = la7Var;
        this.n = z77Var;
        this.r = z77Var2;
        this.s = storyItem;
    }
}
