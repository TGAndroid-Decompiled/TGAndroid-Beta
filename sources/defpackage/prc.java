package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class prc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public prc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        dze.d(1, allocate);
        dze.d(0, allocate);
        dze.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        dze.d(this.f, allocate);
        dze.d(this.h, allocate);
        dze.b(allocate, 72.0d);
        dze.b(allocate, 72.0d);
        allocate.putInt(0);
        dze.d(1, allocate);
        allocate.put((byte) (pbf.b(this.n) & 255));
        allocate.put(pbf.a(this.n));
        int b = pbf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        dze.d(24, allocate);
        dze.d(65535, allocate);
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
