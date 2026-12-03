package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class jpc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public jpc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        wwe.d(1, allocate);
        wwe.d(0, allocate);
        wwe.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        wwe.d(this.f, allocate);
        wwe.d(this.h, allocate);
        wwe.b(allocate, 72.0d);
        wwe.b(allocate, 72.0d);
        allocate.putInt(0);
        wwe.d(1, allocate);
        allocate.put((byte) (e9f.b(this.n) & 255));
        allocate.put(e9f.a(this.n));
        int b = e9f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        wwe.d(24, allocate);
        wwe.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override
    public final long getSize() {
        int i;
        long b = b();
        long j = 78 + b;
        if (b + 86 >= 4294967296L) {
            i = 16;
        } else {
            i = 8;
        }
        return j + i;
    }
}
