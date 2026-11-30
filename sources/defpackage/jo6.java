package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jo6 implements Runnable {
    public final byte a = 0;
    public final MediaController b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final i87 h;
    public final y57 n;
    public final y57 r;
    public final TL_stories.StoryItem s;
    public final Object w;

    public jo6(MediaController mediaController, int i, int i2, long j, long j2, i87 i87Var, y57 y57Var, y57 y57Var2, TL_stories.StoryItem storyItem, n7a n7aVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = i87Var;
        this.n = y57Var;
        this.r = y57Var2;
        this.s = storyItem;
        this.w = n7aVar;
    }

    @Override
    public final void run() {
        long b2;
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                String[] strArr = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (n7a) obj);
                return;
            default:
                jt6 jt6Var = (jt6) obj;
                long j = this.e;
                long j2 = this.f;
                i87 i87Var = this.h;
                y57 y57Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.m0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = Integer.MIN_VALUE;
                tL_document.id = jt6Var.e;
                int i = this.d;
                tL_document.user_id = pdc.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                kha.x();
                mediaController.k1 = new File(jt6Var.a);
                tc4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = t60.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    t60.a.add(absolutePath);
                }
                byte[] bArr = null;
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = jt6Var.d;
                    mediaController.m1 = jt6Var.c;
                    mediaController.w1 = jt6Var.b;
                    mediaController.v1 = jt6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = i87Var;
                    y57 y57Var2 = this.n;
                    if (y57Var2 == null) {
                        b2 = 0;
                    } else {
                        b2 = y57.b2(mediaController.i1, y57Var2.k, false, false);
                    }
                    mediaController.o1 = b2;
                    mediaController.i1 = i;
                    mediaController.r1 = y57Var;
                    mediaController.s1 = y57Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    if (file2.exists()) {
                        bArr = MediaController.getWaveform(file2.getAbsolutePath());
                    }
                    gl.d3(new qx4(mediaController, file2, tL_document3, bArr, jt6Var, (byte) 20));
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    mediaController.g1 = null;
                    t60.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                    MediaController.m0(false);
                    gl.d3(new sb2(mediaController, i, j, (byte) 2));
                    return;
                }
        }
    }

    public jo6(MediaController mediaController, int i, jt6 jt6Var, int i2, long j, long j2, i87 i87Var, y57 y57Var, y57 y57Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = jt6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = i87Var;
        this.n = y57Var;
        this.r = y57Var2;
        this.s = storyItem;
    }
}
