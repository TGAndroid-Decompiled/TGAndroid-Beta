package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class vr6 implements Runnable {
    public final byte a = 0;
    public final MediaController b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final wb7 h;
    public final k97 n;
    public final k97 r;
    public final TL_stories.StoryItem s;
    public final Object w;

    public vr6(MediaController mediaController, int i, int i2, long j, long j2, wb7 wb7Var, k97 k97Var, k97 k97Var2, TL_stories.StoryItem storyItem, gca gcaVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = wb7Var;
        this.n = k97Var;
        this.r = k97Var2;
        this.s = storyItem;
        this.w = gcaVar;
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
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (gca) obj);
                return;
            default:
                tw6 tw6Var = (tw6) obj;
                long j = this.e;
                long j2 = this.f;
                wb7 wb7Var = this.h;
                k97 k97Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = Integer.MIN_VALUE;
                tL_document.id = tw6Var.e;
                int i = this.d;
                tL_document.user_id = uic.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                fma.x();
                mediaController.k1 = new File(tw6Var.a);
                df4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = w70.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    w70.a.add(absolutePath);
                }
                byte[] bArr = null;
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = tw6Var.d;
                    mediaController.m1 = tw6Var.c;
                    mediaController.w1 = tw6Var.b;
                    mediaController.v1 = tw6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = wb7Var;
                    k97 k97Var2 = this.n;
                    if (k97Var2 == null) {
                        c2 = 0;
                    } else {
                        c2 = k97.c2(mediaController.i1, k97Var2.k, false, false);
                    }
                    mediaController.o1 = c2;
                    mediaController.i1 = i;
                    mediaController.r1 = k97Var;
                    mediaController.s1 = k97Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    if (file2.exists()) {
                        bArr = MediaController.getWaveform(file2.getAbsolutePath());
                    }
                    ul.e3(new r05(mediaController, file2, tL_document3, bArr, tw6Var, (byte) 20));
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    mediaController.g1 = null;
                    w70.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                    MediaController.l0(false);
                    ul.e3(new dd2(mediaController, i, j, (byte) 2));
                    return;
                }
        }
    }

    public vr6(MediaController mediaController, int i, tw6 tw6Var, int i2, long j, long j2, wb7 wb7Var, k97 k97Var, k97 k97Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = tw6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = wb7Var;
        this.n = k97Var;
        this.r = k97Var2;
        this.s = storyItem;
    }
}
